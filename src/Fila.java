public class Fila {

    private No cabeca;

    //52 67
    //61
    public void enqueue(int valor){
        No no = new No();
        if (cabeca == null){
            no.setValor(valor);
            no.setProximo(cabeca);
            cabeca = no;
        }
        else {
            if (valor >= 60){
                No atual = cabeca;
                No anterior = null;
                while (atual.getValor() < 60){
                    anterior = atual;
                    atual = atual.getProximo();
                }
                no.setValor(valor);
                no.setProximo(atual);
                anterior.setProximo(no);
            }
            else {
                no.setValor(valor);
                no.setProximo(cabeca);
                cabeca = no;
            }
        }
    }

    public void dequeue(){
        No atual = cabeca;
        No anterior = null;
        if (atual == null){
            System.out.println("Fila vazia!");
        }
        else {
            while (atual.getProximo() != null){
                anterior = atual;
                atual = atual.getProximo();
            }

            anterior.setProximo(null);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        No no = cabeca;
        sb.append("[");

        while (no != null){
            sb.append(no.getValor() + " ");
            no = no.getProximo();
        }

        sb.append("]");

        return sb.toString();
    }
}
