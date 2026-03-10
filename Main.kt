fun main()
{
    val parser=RSSParser()
    val url="http://rss.cnn.com/rss/edition.rss"

    try
    {
        val stiri=parser.parse(url)
        println("Feed: "+stiri.title)
        stiri.showAll()
    }
    catch(e: Exception)
    {
        println("Eroare la procesarea feed-ului: ${e.message}")
    }
}