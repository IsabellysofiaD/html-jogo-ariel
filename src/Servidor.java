import com.sun.net.httpserver.HttpServer;
import  java.io.OutputStream;
import java.nio.charset.*;
import java.net.InetSocketAddress;

public class Servidor {

    public static void main(String[] args) throws Exception {

        // Escuta em todas as interfaces de rede
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", 8080), 0);

        servidor.createContext("/", troca -> enviarResposta(troca,"Olá Mundo"));
        servidor.createContext("/sobre", troca -> enviarResposta(troca,"<h1> Sobre </h1>"));
        servidor.createContext("/contado", troca -> enviarResposta(troca,"<h2> contado </h2>"));
        servidor.createContext("/ajuda", troca -> enviarResposta(troca,"<h2> ajuda </h2>"));
        servidor.createContext("/servicos", troca -> enviarResposta(troca,"<h2> servicos </h2>"));
        servidor.createContext("/agradecimento", troca -> enviarResposta(troca,"<h2> agradecimento </h2>"));

        servidor.createContext("/jogos", troca -> enviarResposta(troca,"<h1> Jogos </h1> <ul> <li>roblox</li><li>minecraft</li></ul><a href=\"/musicas\"> Musicas </a>"));
        servidor.createContext("/musicas", troca -> enviarResposta(troca,"<h1> Musica </h1> <ul> <li>baby</li><li>roar</li></ul><a href=\"/series\"> Series </a>\" "));
        servidor.createContext("/series", troca -> enviarResposta(troca,"<h1> Series </h1><ul> <li>emilly em paris</li><li>gossip girl</li></ul><a href=\"/index\"> Pagina inicial </a>\""));


        //rotas dinamicas
        servidor.createContext("/boasvindas", troca-> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = consulta.replace("nome=","");
            String resposta = "Seja bem-vindo " + nome;
            enviarResposta(troca,resposta);
        });

        servidor.createContext("/index", troca -> {
            String html = """
                    <!DOCTYPE html>
                                        <html lang="en">
                                        <head>
                                            <meta charset="UTF-8">
                                            <meta name="viewport" content="width=device-width, initial-scale=1.0">
                                            <title>Document</title>
                    
                                            <style>
                                                h1{
                                                    color:rgb(255, 207, 231);
                                                    background-color: rgb(255, 4, 171);
                    
                                                   }\s
                                                   body{
                                                    background:linear-gradient(100deg, #ff2eb9, #ffbbeb);
                                                    text-align: center;
                                                }
                                                .botao{
                                                    display: inline-blokc;
                                                    margin: 15px;
                                                    padding: 20px;
                                                    background-color: lavenderblush;
                                                    color:rgb(255, 4, 171);
                                                    text-decoration:none;
                                                    border-radius: 30px;
                                                    box-shadow: 0 4px 10px rgba(0, 0, 0, 1);\s
                    
                                                }
                    
                                                .botao:hover{
                                                   color:rgb(49, 0, 25);
                                                    background-color: rgb(255, 4, 171);
                    
                                                }
                                            </style>
                    
                                        </head>
                                        <body>
                                            <h1>Bem-vindo ao mundo da Isabelly Sofia</h1>
                                            <a href="/jogos" class="botao"> Jogos</a>
                                            <a href="/musicas" class="botao"> musicas</a>
                                            <a href="/series" class="botao"> series</a>
                    
                    
                                        </body>
                                        </html>
                    
                    """;
                     enviarResposta(troca, html);
                });




        // Iniciar o Serviodr
        servidor.start();

        //  Mater o servidor ativo
        while (true){
            Thread.sleep(1000);
        }
    }
    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca,String resposta) throws java.io.IOException{
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);

        troca.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        troca.sendResponseHeaders(200,bytes.length);


        try(OutputStream os = troca.getResponseBody()){
            os.write(bytes);


        }
    }
}
