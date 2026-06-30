package factory;

public class RelatorioFactory {
    public static Relatorio criarRelatorio(String tipo){
        if(tipo.equalsIgnoreCase("simples")){
            return new RelatorioSimples();
        }

        return new RelatorioSimples();
    }
}
