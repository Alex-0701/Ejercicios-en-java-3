public static void main(String args[]) { 
   File fichero = new File("FicheroEjemplo.txt"); 

   if (fichero.exists()) { 
     System.out.println("Nombre del archivo "+ fichero.getName()); 
   } 

   fichero.delete(); 
}
