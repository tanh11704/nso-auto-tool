package ru.playsoftware.j2meloader.util;

import android.util.SparseIntArray;
import com.google.gson.TypeAdapter;
import defpackage.C0227ej;
import defpackage.C0370ij;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SparseIntArrayAdapter extends TypeAdapter<SparseIntArray> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public SparseIntArray read(C0227ej c0227ej) {
        int iW = c0227ej.W();
        if (iW == 9) {
            c0227ej.S();
            return null;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (iW != 6) {
            c0227ej.o();
            while (c0227ej.J()) {
                sparseIntArray.put(Integer.parseInt(c0227ej.Q()), c0227ej.O());
            }
            c0227ej.v();
            return sparseIntArray;
        }
        try {
            JSONArray jSONArray = new JSONArray(c0227ej.U());
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                sparseIntArray.put(jSONObject.getInt("key"), jSONObject.getInt("value"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return sparseIntArray;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(C0370ij c0370ij, SparseIntArray sparseIntArray) throws IOException {
        c0370ij.q();
        for (int i = 0; i < sparseIntArray.size(); i++) {
            c0370ij.x(Integer.toString(sparseIntArray.keyAt(i))).K(sparseIntArray.valueAt(i));
        }
        c0370ij.v();
    }
}
