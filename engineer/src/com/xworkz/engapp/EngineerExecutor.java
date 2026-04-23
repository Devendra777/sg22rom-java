package com.xworkz.engapp;

import com.xworkz.engapp.engieer.Engineer;
import com.xworkz.engapp.engieer.ec.EcEngineer;
import com.xworkz.engapp.engieer.mech.MechEngineer;

public class EngineerExecutor {

    public static void main(String[] args) {

        Engineer engineer  = new EcEngineer();
        engineer.solveProblem();

        Engineer m = new MechEngineer();
        m.solveProblem();

       MechEngineer ec = (MechEngineer) m;
        ec.designModules();


/*
      EcEngineer ecEngineer   = (EcEngineer) engineer;
        ecEngineer.buildChips();*/
    }
}
