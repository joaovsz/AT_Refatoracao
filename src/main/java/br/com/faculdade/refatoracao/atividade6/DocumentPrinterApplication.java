package br.com.faculdade.refatoracao.atividade6;

import java.util.List;

public class DocumentPrinterApplication {
    public static void main(String[] args) {
        List<Document> documents = List.of(
                new PdfDocument(),
                new HtmlDocument(),
                new MarkdownDocument()
        );

        documents.forEach(Document::print);
    }
}
