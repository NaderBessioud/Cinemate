package com.example.cinema_reservation.UI;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;

public class dialogModif extends AppCompatDialogFragment {
    private EditText E1,E2,E3,E4,E5;
    private Button Btn;
    private static final String BASE_URL = "http://192.168.1.2:8080/";

    public Button getBtn() {
        return Btn;
    }

    public void setBtn(Button btn) {
        Btn = btn;
    }

    public EditText getE1() {
        return E1;
    }

    public EditText getE2() {
        return E2;
    }

    public EditText getE3() {
        return E3;
    }

    public EditText getE4() {
        return E4;
    }

    public void setE1(EditText e1) {
        E1 = e1;
    }

    public void setE2(EditText e2) {
        E2 = e2;
    }

    public void setE3(EditText e3) {
        E3 = e3;
    }

    public void setE4(EditText e4) {
        E4 = e4;
    }

    public EditText getE5() {
        return E5;
    }

    public void setE5(EditText e5) {
        E5 = e5;
    }

   /* @NonNull
    @Override
   /* public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
       /* AlertDialog.Builder AB=new AlertDialog.Builder(getActivity());
        LayoutInflater LI=getActivity().getLayoutInflater();
        View V=LI.inflate(R.layout.dialog_modif,null);
        AB.setView(V).setTitle("Modiffier un film");
       /* E1=(EditText)V.findViewById(R.id.EID);
        E2=(EditText)V.findViewById(R.id.ET1);
        E3=(EditText)V.findViewById(R.id.ES1);
        E4=(EditText)V.findViewById(R.id.EP1);
        E5=(EditText)V.findViewById(R.id.EA1);
        Btn=(Button)V.findViewById(R.id.BtModiffierF);

        return AB.create();*/
    }

