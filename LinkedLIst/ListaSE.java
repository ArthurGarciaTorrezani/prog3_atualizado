public class ListaSE {
     Celula primeiro;

     public ListaSE() {
          primeiro = null;
     }

     public void inserirNoInicio(Celula c) {
          c.prox = primeiro;
          primeiro = c;
     }

     public void inserirNoIFinal(Celula c) {
          if (c == null) {

          } else {
               Celula aux = primeiro;
               while (aux.prox != null) { // 1.2 2.3 3.0
                    aux = aux.prox; // 1.2
               }
               aux.prox = c;
          }
     }

     public void imprimir() { // 1.2 2.3 3.0
          Celula aux = primeiro;
          while (aux != null) {
               System.out.println("valor:" + aux.valor);
               aux = aux.prox;
          }
     }

     public void inserirNoMeio(Celula c) { // 1 2 3 4 5
          Celula aux = primeiro;

          if (aux.prox == null) { // verifica se tem 1 objeto
               if (aux.valor > c.valor) {
                    inserirNoInicio(c);
               }
               if (aux.valor < c.valor) {
                    inserirNoIFinal(c);
               }
          }else{
               while (aux.prox != null) {
                    if (c.valor > aux.valor && c.valor < aux.prox.valor) {
                         c.prox = aux.prox;
                         aux.prox = c;
                    }
                    aux = aux.prox;
               }
          }
     }
     public void removerNoFinal(Celula c){
          Celula aux = primeiro;
          while (aux.prox.prox != null) {
               aux = aux.prox;
          }
          aux.prox = null;
          c = null;
     }

     public void removerNumeroPar(){
          Celula aux = primeiro;
          Celula anterior = null;
          if(aux != null){ // se a lista ta vazia
               if(aux.prox != null){ // se so tem 1 elemento
                   while(aux.prox != null){
                        if(aux.equals(primeiro)){
                             if(aux.valor % 2 == 0){
                                  primeiro = aux.prox;
                                  aux.prox = null;
                             }else{
                                  anterior = aux;
                                  aux = aux.prox;
                             }
                        }else{
                             if(aux.valor % 2 == 0){
                                  anterior.prox = aux.prox;
                                  aux.prox = null;
                                  aux = anterior.prox;
                             }
                        }
                   }
               }
          }
     }

     public  int tamanhoLista(Celula c){
          Celula aux = c;
          int tamanho = 0;
          if(aux == null){
               return 0;
          }
          if(aux.prox == null){
               System.out.println(c.valor+"ultimo");
               return 1;
          }else{
               aux = aux.prox;
               System.out.println(c.valor);
               return tamanhoLista(aux)+1;
          }
     }

     public Num tres(int[] v1, int[] v2){
          Num cabeca = new Num(-1);
          cabeca.prox = cabeca;
          Num aux = cabeca.prox;

          int cont = 0;

          Num num1 = new Num(0);
          Num num2 = new Num(0);

          while (aux.prox != cabeca){

               num1.valor = v1[cont];
               num2.valor = v2[cont];

               num1.prox = num2;
               num2.prox = cabeca;

               aux.prox = num1;
               aux = num2;

          }
          return num2;
     }
}