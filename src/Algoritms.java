
public class Algoritms {
    
    /*EQUIPO LOS BACKYARDIGANS
    ESCOBAR GARCÍA JULIO ALONSO
    ESTRADA WONG ALVARO RAFAEL
    RAMIREZ MATA ROBERTO
    GUTIERREZ CARRILLO DIEGO ROMAN
    CHAVEZ ANDRADE HUGO LEMUEL
    */
    public static int[] bubblesort(int []v){
      for(int i=0; i<v.length; i++){
         for(int j=0; j<v.length-i-1; j++){
         
            if(v[j]>v[j+1]){
               int m = v[j];
               v[j]=v[j+1];
               v[j+1]=m;
            }
         }
      }
      return v;
   }//bubble sort-----------------------------
   public static int[] shellsort(int[]vect){
      int n = vect.length;
      for(int gap=n/2; gap>0; gap/=2){
         for(int i=gap; i<n; i++){
            int val = vect[i];
            int j;
            
            j = i;
            while (j >= gap && vect[j - gap] > val) {
                vect[j] = vect[j - gap];
                j -= gap;
            }
            vect[j]=val;
         }
      }
      return vect;
   }//shellsort-------------------------------------
   public static int[] qsort(int []vect, int inicio, int fin){
      if(inicio<fin){
         int pospivote = pivote(vect, inicio, fin);
         
         qsort(vect, inicio, pospivote-1);//---------------->RECURSIVIDAD
         
         qsort(vect, pospivote+1, fin);//------------------->RECURSIVIDAD
      }
      return vect;
   }//fukin quicksort------------------------------------------------------
   
   public static int pivote(int[]vect, int inicio, int fin){
   
      int pivot = vect[fin];
      int i=inicio-1;
      
      for(int j=inicio; j<fin; j++){
         if(vect[j]<=pivot){
            i++;
            
            int val = vect[i];
            vect[i] = vect[j];
            vect[j] = val;
         }
      }
      //colocar el pivote en la posición final
      
       int dv = vect[i+1];
       vect[i+1]=vect[fin];
       vect[fin]=dv;
       return i+1;
       
   }//ubicar pivote---------------------------------------
   //final quicksort
   public static int getMax(int[]vect){
      int max=vect[0];
      for(int i=0; i<vect.length; i++){
         if(vect[i]>max){
            max=vect[i];
         }
      }
      return max;
   }//tomar el valor mas alto
   
   public static void countingsort(int vect[], int exp){
    int n = vect.length;
        int output[] = new int[n]; // vectay temporal
        int count[] = new int[10]; // dígitos 0-9

        // Inicializamos el conteo en 0
        for (int i = 0; i < 10; i++)
            count[i] = 0;

        // Contamos cuántos elementos tienen ese dígito
        for (int i = 0; i < n; i++)
            count[(vect[i] / exp) % 10]++;

        // Transformamos count para que tenga posiciones reales
        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        // Construimos el vectay de salida (importante hacerlo de derecha a izquierda para estabilidad)
        for (int i = n - 1; i >= 0; i--) {
            int digito = (vect[i] / exp) % 10;
            output[count[digito] - 1] = vect[i];
            count[digito]--;
        }

        // Copiamos al vectay original
        for (int i = 0; i < n; i++)
            vect[i] = output[i];
   
   }//termina countingsort
   
   public static int[] radixsort(int vect[]){
      int max=getMax(vect);
      for (int exp = 1; max / exp > 0; exp *= 10){
         countingsort(vect, exp);
      }
      return vect;
   }//radix sort--------------------------------------
   
   public static void mostrar(int []vec){
      String cad="";
      for(int i=0; i<vec.length; i++){
         cad+=vec[i]+" ";
      }
      //showMessageDialog(null,cad);
      System.out.println(cad);
   }//mostrar vector---------------------------

}
