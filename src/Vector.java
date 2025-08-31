
import java.util.Arrays;


public class Vector {
    /*EQUIPO LOS BACKYARDIGANS
    ESCOBAR GARCÍA JULIO ALONSO
    ESTRADA WONG ALVARO RAFAEL
    RAMIREZ MATA ROBERTO
    GUTIERREZ CARRILLO DIEGO ROMAN
    CHAVEZ ANDRADE HUGO LEMUEL
    */
    private int n;
    private int[]a;
    
     public Vector(){
         this.n=n;
         n=10000;
         a= new int[n];
        for(int i=0; i<n; i++){
           int x = (int) (Math.random() * (100 - 1 + 1) )+ 1;
           a[i]= x;
        }
     }//Vector-------------------------------------
     public String toString(){
         return Arrays.toString(a);
     }//toString----------------------------------

    public int[] getA() {
        return a;
    }//getter del vector-------------------------
     
   
}//class-----------------------------------------
