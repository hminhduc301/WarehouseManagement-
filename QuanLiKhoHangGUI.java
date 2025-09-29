package project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Vector;

public class QuanLiKhoHangGUI extends JFrame {

    private JTextField txtMaSP, txtTenSP, txtNhaCungCap, txtNgayNhap, txtNgayXuat, txtPhanLoai, txtDonViTinh;
    private JButton btnThem, btnXoa, btnSua, btnHienThi, btnXuatBaoCao, btnTimSP;
    private JTable productTable;
    private DefaultTableModel tableModel;

    private ArrayList<SanPham> danhSachSanPham = new ArrayList<>();
    private final String DATA_FILE = "kho_hang.txt";

    public QuanLiKhoHangGUI() {
        setTitle("CHƯƠNG TRÌNH QUẢN LÍ KHO HÀNG");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Mã Sản phẩm:"), gbc);
        gbc.gridy++;
        inputPanel.add(new JLabel("Tên Sản phẩm:"), gbc);
        gbc.gridy++;
        inputPanel.add(new JLabel("Nhà Cung cấp:"), gbc);
        gbc.gridy++;
        inputPanel.add(new JLabel("Ngày Nhập kho:"), gbc);
        gbc.gridy++;
        inputPanel.add(new JLabel("Ngày Xuất kho:"), gbc);
        gbc.gridy++;
        inputPanel.add(new JLabel("Phân loại hàng:"), gbc);
        gbc.gridy++;
        inputPanel.add(new JLabel("Đơn vị tính:"), gbc);

        txtMaSP = new JTextField(15);
        txtTenSP = new JTextField(15);
        txtNhaCungCap = new JTextField(15);
        txtNgayNhap = new JTextField(15);
        txtNgayXuat = new JTextField(15);
        txtPhanLoai = new JTextField(15);
        txtDonViTinh = new JTextField(15);

        gbc.gridx = 1;
        gbc.gridy = 0;
        inputPanel.add(txtMaSP, gbc);
        gbc.gridy++;
        inputPanel.add(txtTenSP, gbc);
        gbc.gridy++;
        inputPanel.add(txtNhaCungCap, gbc);
        gbc.gridy++;
        inputPanel.add(txtNgayNhap, gbc);
        gbc.gridy++;
        inputPanel.add(txtNgayXuat, gbc);
        gbc.gridy++;
        inputPanel.add(txtPhanLoai, gbc);
        gbc.gridy++;
        inputPanel.add(txtDonViTinh, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnThem = new JButton("Thêm");
        btnXoa = new JButton("Xoá");
        btnSua = new JButton("Sửa");
        btnHienThi = new JButton("Hiển Thị");
        btnXuatBaoCao = new JButton("Xuất báo cáo");
        btnTimSP = new JButton("Tìm sản phẩm");

        buttonPanel.add(btnThem);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnHienThi);

        JPanel bottomButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomButtonPanel.add(btnXuatBaoCao);
        bottomButtonPanel.add(btnTimSP);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(inputPanel, BorderLayout.CENTER);

        JPanel combinedButtonPanel = new JPanel(new GridLayout(2, 1));
        combinedButtonPanel.add(buttonPanel);
        combinedButtonPanel.add(bottomButtonPanel);

        leftPanel.add(combinedButtonPanel, BorderLayout.SOUTH);

        String[] columnNames = {"STT", "Mã sản phẩm", "Tên Sản phẩm", "Nhà cung cấp", "Ngày nhập kho", "Ngày xuất kho", "Loại hàng", "Đơn vị"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        productTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(productTable);

        JLabel titleLabel = new JLabel("CHƯƠNG TRÌNH QUẢN LÍ KHO HÀNG", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        add(titleLabel, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);
        add(tableScrollPane, BorderLayout.CENTER);

        btnThem.addActionListener(e -> themSanPham());
        btnHienThi.addActionListener(e -> hienThiDanhSach());
        btnXoa.addActionListener(e -> xoaSanPham());
        btnSua.addActionListener(e -> suaSanPham());
        btnTimSP.addActionListener(e -> timSanPham());
        btnXuatBaoCao.addActionListener(e -> xuatBaoCao());

        productTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && productTable.getSelectedRow() != -1) {
                dienThongTinVaoForm();
            }
        });

        loadDataFromFile();
        hienThiDanhSach();
    }

    private void dienThongTinVaoForm() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow != -1) {
            SanPham sp = danhSachSanPham.get(selectedRow);
            txtMaSP.setText(sp.getMaSP());
            txtTenSP.setText(sp.getTenSP());
            txtNhaCungCap.setText(sp.getNhaCungCap());
            txtNgayNhap.setText(sp.getNgayNhapKho());
            txtNgayXuat.setText(sp.getNgayXuatKho());
            txtPhanLoai.setText(sp.getPhanLoai());
            txtDonViTinh.setText(sp.getDonViTinh());
        }
    }

    private void themSanPham() {
        String maSP = txtMaSP.getText().trim();
        String tenSP = txtTenSP.getText().trim();

        if (maSP.isEmpty() || tenSP.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã sản phẩm và Tên sản phẩm không được để trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSP().equalsIgnoreCase(maSP)) {
                JOptionPane.showMessageDialog(this, "Mã sản phẩm đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        String nhaCungCap = txtNhaCungCap.getText().trim();
        String ngayNhap = txtNgayNhap.getText().trim();
        String ngayXuat = txtNgayXuat.getText().trim();
        String phanLoai = txtPhanLoai.getText().trim();
        String donViTinh = txtDonViTinh.getText().trim();

        SanPham sp = new SanPham(maSP, tenSP, nhaCungCap, ngayNhap, ngayXuat, phanLoai, donViTinh);
        danhSachSanPham.add(sp);
        saveDataToFile();
        hienThiDanhSach();
        clearTextFields();
        JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
    }

    private void suaSanPham() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một sản phẩm để sửa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maSP = txtMaSP.getText().trim();
        String tenSP = txtTenSP.getText().trim();

        if (maSP.isEmpty() || tenSP.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã sản phẩm và Tên sản phẩm không được để trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        SanPham spToUpdate = danhSachSanPham.get(selectedRow);
        spToUpdate.setMaSP(maSP);
        spToUpdate.setTenSP(tenSP);
        spToUpdate.setNhaCungCap(txtNhaCungCap.getText().trim());
        spToUpdate.setNgayNhapKho(txtNgayNhap.getText().trim());
        spToUpdate.setNgayXuatKho(txtNgayXuat.getText().trim());
        spToUpdate.setPhanLoai(txtPhanLoai.getText().trim());
        spToUpdate.setDonViTinh(txtDonViTinh.getText().trim());

        saveDataToFile();
        hienThiDanhSach();
        JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm thành công!");
    }

    private void hienThiDanhSach() {
        tableModel.setRowCount(0);
        int stt = 1;
        for (SanPham sp : danhSachSanPham) {
            Vector<Object> row = new Vector<>();
            row.add(stt++);
            row.add(sp.getMaSP());
            row.add(sp.getTenSP());
            row.add(sp.getNhaCungCap());
            row.add(sp.getNgayNhapKho());
            row.add(sp.getNgayXuatKho());
            row.add(sp.getPhanLoai());
            row.add(sp.getDonViTinh());
            tableModel.addRow(row);
        }
    }

    private void xoaSanPham() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một sản phẩm để xóa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            danhSachSanPham.remove(selectedRow);
            saveDataToFile();
            hienThiDanhSach();
            clearTextFields();
            JOptionPane.showMessageDialog(this, "Xóa sản phẩm thành công!");
        }
    }

    private void timSanPham() {
        String keyword = JOptionPane.showInputDialog(this, "Nhập mã hoặc tên sản phẩm cần tìm:");
        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }
        keyword = keyword.trim().toLowerCase();

        tableModel.setRowCount(0);
        int stt = 1;
        boolean found = false;
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSP().toLowerCase().contains(keyword) || sp.getTenSP().toLowerCase().contains(keyword)) {
                Vector<Object> row = new Vector<>();
                row.add(stt++);
                row.add(sp.getMaSP());
                row.add(sp.getTenSP());
                row.add(sp.getNhaCungCap());
                row.add(sp.getNgayNhapKho());
                row.add(sp.getNgayXuatKho());
                row.add(sp.getPhanLoai());
                row.add(sp.getDonViTinh());
                tableModel.addRow(row);
                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy sản phẩm nào khớp với từ khóa.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            hienThiDanhSach();
        }
    }

    private void xuatBaoCao() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Lưu báo cáo");
        fileChooser.setSelectedFile(new File("BaoCaoKhoHang.txt"));

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileToSave))) {
                writer.write("BÁO CÁO TỒN KHO\n");
                writer.write("=================================================================================================\n");
                writer.write(String.format("%-5s | %-15s | %-25s | %-20s | %-15s | %-15s\n", "STT", "Mã SP", "Tên Sản Phẩm", "Nhà Cung Cấp", "Ngày Nhập", "Đơn Vị"));
                writer.write("-------------------------------------------------------------------------------------------------\n");

                int stt = 1;
                for (SanPham sp : danhSachSanPham) {
                    writer.write(String.format("%-5d | %-15s | %-25s | %-20s | %-15s | %-15s\n", stt++, sp.getMaSP(), sp.getTenSP(), sp.getNhaCungCap(), sp.getNgayNhapKho(), sp.getDonViTinh()));
                }
                writer.write("=================================================================================================\n");
                JOptionPane.showMessageDialog(this, "Xuất báo cáo thành công tại: " + fileToSave.getAbsolutePath(), "Thành công", JOptionPane.INFORMATION_MESSAGE);

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xuất báo cáo: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearTextFields() {
        txtMaSP.setText("");
        txtTenSP.setText("");
        txtNhaCungCap.setText("");
        txtNgayNhap.setText("");
        txtNgayXuat.setText("");
        txtPhanLoai.setText("");
        txtDonViTinh.setText("");
        txtMaSP.requestFocus();
        productTable.clearSelection();
    }

    private void saveDataToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(danhSachSanPham);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void loadDataFromFile() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                danhSachSanPham = (ArrayList<SanPham>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                danhSachSanPham = new ArrayList<>();
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new QuanLiKhoHangGUI().setVisible(true));
    }
}
