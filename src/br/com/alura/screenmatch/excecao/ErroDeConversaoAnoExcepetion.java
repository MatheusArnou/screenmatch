package br.com.alura.screenmatch.excecao;

public class ErroDeConversaoAnoExcepetion extends RuntimeException{
    private String msg;
    public ErroDeConversaoAnoExcepetion(String msg){
        this.msg = msg;
    }

    @Override
    public String getMessage() {
        return this.msg;
    }
}
