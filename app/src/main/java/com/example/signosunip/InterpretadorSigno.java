package com.example.signosunip;

import java.util.ArrayList;

public class InterpretadorSigno {

    private ArrayList<Signo> signos = new ArrayList<Signo>(){{
        add(new Signo(20, 1, 19, 2,
                "Aquario","@drawable/aquario_ico"));
        add(new Signo(20, 2, 20, 3,
                "Peixes","@drawable/peixes_ico"));
        add(new Signo(21, 3, 19, 4,
                "Áries","@drawable/aries_ico"));
        add(new Signo(20, 4, 20, 5,
                "Touro","@drawable/touro_ico"));
        add(new Signo(21, 5, 20, 6,
                "Gêmeos","@drawable/gemeos_ico"));
        add(new Signo(21, 6, 22, 7,
                "Câncer","@drawable/cancer_ico"));
        add(new Signo(23, 7, 22, 8,
                "Leão","@drawable/leao_ico"));
        add(new Signo(23, 8, 22, 9,
                "Virgem","@drawable/virgem_ico"));
        add(new Signo(23, 9, 22, 10,
                "Libra","@drawable/libra_ico"));
        add(new Signo(23, 10, 22, 11,
                "Escorpião","@drawable/escorpiao_ico"));
        add(new Signo(23, 11, 22, 12,
                "Sagitário","@drawable/sagitario_ico"));
        add(new Signo(22, 12, 19, 1,
                "Capricórnio","@drawable/capricornio_ico"));
    }};

    public Signo interpretar(int dia, int mes) {
        Signo signo = null;

        for (Signo s: signos)  {

            if(s.getMesInicio() == mes && dia >= s.getDiaInicio()) {
                signo = s;

                break;
            } else if (s.getMesFim() == mes && dia <= s.getDiaFim()) {
                signo = s;

                break;
            }
        }

        return signo;
    }
}
