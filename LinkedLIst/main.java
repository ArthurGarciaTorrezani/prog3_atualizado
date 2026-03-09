public class main{
     public static void main(String[] args){

          Celula um = new Celula(1);
          Celula dois = new Celula(2);
          Celula tres = new Celula(3);
          Celula quatro = new Celula(4);
          Celula cinco = new Celula(5);
          Celula seis = new Celula(6);

          ListaSE lista = new ListaSE();

          lista.inserirNoInicio(seis);
          lista.inserirNoInicio(cinco);
          lista.inserirNoInicio(quatro);
          lista.inserirNoInicio(dois);
          lista.inserirNoInicio(um);

          lista.inserirNoMeio(tres);

          lista.imprimir();

     }
}