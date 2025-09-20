package com.example.bienlai;

import java.util.ArrayList;
import java.util.List;

public class QuanLyBienLai {
    private final List<BienLai> ds = new ArrayList<>();

    public void them(BienLai bl) { ds.add(bl); }

    public List<BienLai> tatCa() { return new ArrayList<>(ds); }
}
