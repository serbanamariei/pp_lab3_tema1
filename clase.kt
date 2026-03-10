import java.time.LocalDateTime
import org.jsoup.Jsoup
import org.jsoup.parser.Parser

data class FeedItem(
    val title: String,
    val link: String,
    val description: String,
    val pubDate: LocalDateTime
)

class RSSFeed(
    val title: String,
    val link: String,
    val description: String,
    val pubDate: LocalDateTime
)
{
    private val items=mutableListOf<FeedItem>()

    fun addItem(item: FeedItem)
    {
        items.add(item)
    }

    fun getAllItems(): List<FeedItem>
    {
        return items.toList()
    }

    fun getLatest(n: Int): List<FeedItem>
    {
        return items.sortedByDescending { it.pubDate }.take(n)
    }

    fun showAll()
    {
        items.forEach {
            println("Title: "+it.title)
            println("Link: "+it.link)
            println("")
        }
    }
}

class RSSParser
{
    fun parse(url: String): RSSFeed
    {
        val doc=Jsoup.connect(url).parser(Parser.xmlParser()).get()

        val title=doc.selectFirst("channel > title")?.text() ?:""
        val link=doc.selectFirst("channel > link")?.text() ?: url
        val desc=doc.selectFirst("channel > description")?.text() ?: ""

        val feed=RSSFeed(title, link, desc, LocalDateTime.now())
        doc.select("item").forEach{ element->
            val item=FeedItem(
                title=element.selectFirst("title")?.text() ?: "",
                link=element.selectFirst("link")?.text() ?: "",
                description=element.selectFirst("description")?.text() ?: "",
                pubDate=LocalDateTime.now()
            )
            feed.addItem(item)
        }
        return feed
    }
}