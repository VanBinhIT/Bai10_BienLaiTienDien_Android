package com.example.bienlai;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.*;

public class MainActivity extends AppCompatActivity {
    private QuanLyBienLai ql103;
    private EditText edtHoTen103, edtSoNha103, edtMaCongTo103, edtChiSoCu103, edtChiSoMoi103;
    private Button btnThem103, btnAll103;
    private TextView tvTieuDe103;
    private ListView lvBienLai103;

    private ArrayAdapter<String> adapter103;
    private final List<String> dsStr103 = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ql103 = new QuanLyBienLai();

        edtHoTen103 = findViewById(R.id.edtHoTen103);
        edtSoNha103 = findViewById(R.id.edtSoNha103);
        edtMaCongTo103 = findViewById(R.id.edtMaCongTo103);
        edtChiSoCu103 = findViewById(R.id.edtChiSoCu103);
        edtChiSoMoi103 = findViewById(R.id.edtChiSoMoi103);

        btnThem103 = findViewById(R.id.btnThem103);
        btnAll103 = findViewById(R.id.btnAll103);
        tvTieuDe103 = findViewById(R.id.tvTieuDe103);
        lvBienLai103 = findViewById(R.id.lvBienLai103);

        adapter103 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dsStr103);
        lvBienLai103.setAdapter(adapter103);

        btnThem103.setOnClickListener(v -> {
            try {
                String ten = edtHoTen103.getText().toString().trim();
                String soNha = edtSoNha103.getText().toString().trim();
                String ma = edtMaCongTo103.getText().toString().trim();
                int cu = Integer.parseInt(edtChiSoCu103.getText().toString().trim());
                int moi = Integer.parseInt(edtChiSoMoi103.getText().toString().trim());

                KhachHang kh = new KhachHang(ten, soNha, ma);
                BienLai bl = new BienLai(kh, cu, moi);
                ql103.them(bl);

                capNhatDanhSach103(ql103.tatCa());
                clearForm103();
            } catch (Exception e) {
                Toast.makeText(this, "Nhập dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
            }
        });

        btnAll103.setOnClickListener(v -> {
            tvTieuDe103.setText("Danh sách biên lai");
            capNhatDanhSach103(ql103.tatCa());
        });
    }

    private void capNhatDanhSach103(List<BienLai> ds) {
        dsStr103.clear();
        for (BienLai bl : ds) dsStr103.add(bl.toString());
        adapter103.notifyDataSetChanged();
    }

    private void clearForm103() {
        edtHoTen103.setText("");
        edtSoNha103.setText("");
        edtMaCongTo103.setText("");
        edtChiSoCu103.setText("");
        edtChiSoMoi103.setText("");
    }
}
