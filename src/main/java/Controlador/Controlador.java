package Controlador;


import Modelo.Orden;
import Vista.Vista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Controlador implements ActionListener {


    private Vista vista;
    private Orden orden;

    public Controlador(Vista vista, Orden orden) {
        this.vista = vista;
        this.orden = orden;


        vista.getBtnAñadir().addActionListener(this);
        vista.getBtnCalcularTotal().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {


        if(e.getSource() == vista.getBtnAñadir()){
            añadir();
        }


        if(e.getSource() == vista.getBtnCalcularTotal()){
            calcularTotal();
        }
    }


    private void añadir(){


    }


    private void calcularTotal(){


    }
}
