package TaskMaster;

public class tarefa {
    private  String descricao;
    private boolean concluida;

    public tarefa(String descricao) {
        this.descricao = descricao;
        this.concluida = false; // Por padrão, começa não concluida
    }

    // Getters e Setters (encapsulamento)
    public  String getDescricao() {
        return  descricao;
    }

    public boolean isConcluida() {
        return  concluida;
    }
    public void marcarComoConcluida(){
        this.concluida = true;
    }

    @Override
    public String toString() {
        String status = concluida ? "[X]" :  "[ ]";
        return status + " " + descricao;
    }
}
