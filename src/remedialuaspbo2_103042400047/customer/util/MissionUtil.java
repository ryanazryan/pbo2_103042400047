/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package remedialuaspbo2_103042400047.customer.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author Ryan
 */
public class MissionUtil {

    public static String getUserInput() {

        BufferedReader br = new BufferedReader( new InputStreamReader(System.in));

        String inputString = null;

        try {
            inputString = br.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return inputString;
    }
}
