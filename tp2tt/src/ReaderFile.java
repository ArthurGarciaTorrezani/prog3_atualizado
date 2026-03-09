public class ReaderFile {
    Tweet cabeca;

    public ReaderFile(){
        cabeca = new Tweet("-1","-1",-1);
        cabeca.setProx(cabeca);
    }

    public void inserirNoInicio(Tweet tweet){
        tweet.setProx(cabeca.getProx());
        cabeca.setProx(tweet);
    }

    public void imprimir(){
        while (cabeca.getProx() != null && cabeca.getProx().getUserId() != -1){
            System.out.println(cabeca.getHandLabel());
            cabeca = cabeca.getProx();
        }
        System.out.println(cabeca.getHandLabel());
    }
}
