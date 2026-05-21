package emresadetransporte;

import java.util.Scanner;

public class Transpotekiometros {

	public static void main(String[] args) {
                            
                                                                                                
  Scanner sc = new Scanner(System.in);                               
                                                                     
  System.out.print("Cantidad de registros: ");                       
  int n = sc.nextInt();                                              
                                                                     
  int[] datos = new int[n];                                          
                                                                     
  for (int i = 0; i < n; i++) {                                      
      System.out.print("Dato " + (i + 1) + ": ");                    
      datos[i] = sc.nextInt();                                       
  }                                                                  
                                                                     
  int mejorInicio = 0;                                               
  int mejorFin = 0;                                                  
  int mejorLongitud = 0;                                             
                                                                     
  double mejorPromedio = Double.MAX_VALUE;                           
                                                                     
  int inicioActual = 0;                                              
  int sumaActual = 0;                                                
  int longitudActual = 0;                                            
                                                                     
  for (int i = 0; i < n; i++) {                                      
                                                                     
      if (datos[i] >= 0) {                                           
                                                                     
          if (longitudActual == 0) {                                 
              inicioActual = i;                                      
          }                                                          
                                                                     
          sumaActual += datos[i];                                    
          longitudActual++;                                          
                                                                     
      } else {                                                       
                                                                     
          if (longitudActual > 0) {                                  
                                                                     
              double promedio = (double) sumaActual / longitudActual;
                                                                     
              if (longitudActual > mejorLongitud ||                  
                 (longitudActual == mejorLongitud &&                 
                  promedio < mejorPromedio)) {                       
                                                                     
                  mejorLongitud = longitudActual;                    
                  mejorInicio = inicioActual;                        
                  mejorFin = i - 1;                                  
                  mejorPromedio = promedio;                          
              }                                                      
          }                                                          
                                                                     
          sumaActual = 0;                                            
          longitudActual = 0;                                        
      }                                                              
  }                                                                  
                                                                     
  // Verificar última secuencia                                      
  if (longitudActual > 0) {                                          
                                                                     
      double promedio = (double) sumaActual / longitudActual;        
                                                                     
      if (longitudActual > mejorLongitud ||                          
         (longitudActual == mejorLongitud &&                         
          promedio < mejorPromedio)) {                               
                                                                     
          mejorLongitud = longitudActual;                            
          mejorInicio = inicioActual;                                
          mejorFin = n - 1;                                          
          mejorPromedio = promedio;                                  
      }                                                              
  }                                                                  
                                                                     
  System.out.println("\nRacha más extensa:");                        
  System.out.println("Inicio: " + mejorInicio);                      
  System.out.println("Fin: " + mejorFin);                            
  System.out.println("Longitud: " + mejorLongitud);                  
  System.out.println("Promedio: " + mejorPromedio);                  
                                                                         
        sc.close();                                                        
    }                                                                      
}                                                                          