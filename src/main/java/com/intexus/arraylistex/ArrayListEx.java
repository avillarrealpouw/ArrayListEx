/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.intexus.arraylistex;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author avillarr
 */
public class ArrayListEx{

  public static void main(String[] args) throws IOException,FileNotFoundException, URISyntaxException{
    ArrayList<byte[]> a=new ArrayList<>();
    ByteArrayOutputStream baos=new ByteArrayOutputStream();
    File myObj=new File("/home/avillarr/Downloads/test.txt");
    Scanner myReader=new Scanner(myObj);
    while(myReader.hasNextLine()){
      String data1=myReader.nextLine();
      String data2=data1+"\r\n";
      byte[] bytedata=data2.getBytes();
      baos.write(bytedata);
      a.add(bytedata);
      System.out.println(data1);
    }
    for(int i=0;i<a.size();i++){
      int l=a.get(i).length;
      String s2=new String(a.get(i));
      System.out.println(s2);
      //String s1=a.get(i).toString();
      System.out.println(l);
    }
    byte[] totalb= baos.toByteArray();
    File outfile=new File("/home/avillarr/Downloads/test2.txt");
    try (FileOutputStream outstream=new FileOutputStream(outfile)) {
      outstream.write(totalb);
      outstream.flush();
      //BufferedOutputStream boutfile=new BufferedOutputStream(outstream);
      //boutfile.write(totalb);
      //boutfile.flush();
      //boutfile.close();
    }
  }
}
