package Examples;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;



public class Observer {
        public static class Artigo{
        public String titulo;
        public String autor;
        public String email;
        public String topicoavaliacao;

        public Artigo(String titulo, String autor, String email, String topicoavaliacao){
            this.titulo = titulo;
            this.autor = autor;
            this.email = email;
            this.topicoavaliacao = topicoavaliacao;
        }
    }
    public static class Publicadora{
        private ArrayList<Subscriber> subscribers = new ArrayList<Subscriber>();
        private ArrayList<Artigo> artigos = new ArrayList<Artigo>();
        
        public void subscribe(Subscriber subscriber) {
            subscribers.add(subscriber);
        }
        public void unsubscribe(Subscriber subscriber) {
            subscribers.remove(subscriber);
        }
        public void notifySubscribers(Artigo artigo) {
            for (Subscriber subscriber : subscribers) {
                subscriber.update(artigo);
            }
        }
        public void adicionarArtigo(Artigo artigo) {
            artigos.add(artigo);
        }

        public void publicarArtigo(Artigo artigo) {
            adicionarArtigo(artigo);
            System.out.println("Novo artigo publicado!");
            notifySubscribers(artigo);

        }
    }

    public interface Subscriber {
        void update(Artigo artigo);
    }

    public static class Email implements Subscriber {
        @Override
        public void update(Artigo artigo) {
            System.out.println("[EMAIL] Prezado(a) " + artigo.autor + ", agradecemos o envio do seu artigo intitulado " + artigo.titulo);
        }
    }
    
    public static class Stats implements Subscriber {
        private int totalArtigos = 0;
        private Map<String, Integer> contagemPorTopico = new HashMap<String, Integer>();
        
        public int getTotalArtigos() {
            return totalArtigos;
        }

        public Integer getContagemPorTopico(Artigo artigo) {
            return contagemPorTopico.getOrDefault(artigo.topicoavaliacao,0);
        }
        public void addRegistroTopico(Artigo artigo){
            contagemPorTopico.merge(artigo.topicoavaliacao,1, Integer::sum);
        }

        @Override
        public void update(Artigo artigo) {
            totalArtigos++;
            addRegistroTopico(artigo);
            getContagemPorTopico(artigo);
            System.out.println("Estatísticas atualizadas para o artigo: " + artigo.titulo + "Contagem total:" + totalArtigos + "por tópico" + getContagemPorTopico(artigo));

        }
    }

    public static void main(String[] args) {
        Publicadora publicadora = new Publicadora();
        Email emailSubscriber = new Email();
        Stats statsSubscriber = new Stats();

        publicadora.subscribe(emailSubscriber);
        publicadora.subscribe(statsSubscriber);

        publicadora.publicarArtigo(new Artigo("Título do Artigo 1", "Autor 1", "autor1@email.com", "Tecnologia"));
    }
}
