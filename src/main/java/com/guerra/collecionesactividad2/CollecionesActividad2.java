package com.guerra.collecionesactividad2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Martín_Guerra
 */
public class CollecionesActividad2 {
    public static void main(String[] args) {
        List <Alumno>alumnos = new ArrayList();
        alumnos.add(new Alumno("Pepe",7));
        alumnos.add(new Alumno("Fran",8));
        alumnos.add(new Alumno("Lucas",9));
        
        for(Alumno alumno: alumnos){
            System.out.println(alumno);
        }
    }
}
