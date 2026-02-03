package com.alpha.dailynewsapp

import android.content.Context
import androidx.room.Room
import com.alpha.dailynewsapp.Articles.data.ArticlesInterface
import com.alpha.dailynewsapp.Articles.di.ArticlesViewModel
import com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository
import com.alpha.dailynewsapp.Blogs.data.BlogApi
import com.alpha.dailynewsapp.Blogs.di.BlogApiViewModel
import com.alpha.dailynewsapp.Blogs.domain.repository.BlogApiRepository
import com.alpha.dailynewsapp.Database.AppDatabase
import com.alpha.dailynewsapp.Database.ChannelPrefs.di.InfoViewModel
import com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository
import com.alpha.dailynewsapp.Database.NewsDb.di.SavedViewModel
import com.alpha.dailynewsapp.Database.NewsDb.domain.SavedRepository
import com.alpha.dailynewsapp.Details.data.ArticlesDetailsApi
import com.alpha.dailynewsapp.Details.data.BlogsDetailsApi
import com.alpha.dailynewsapp.Details.data.ReportDetailsApi
import com.alpha.dailynewsapp.Details.di.DetailsViewModel
import com.alpha.dailynewsapp.Details.domain.repository.ArticlesDetailsRepository
import com.alpha.dailynewsapp.Details.domain.repository.BlogApiDetailsRepository
import com.alpha.dailynewsapp.Details.domain.repository.ReportApiDetailsRepository
import com.alpha.dailynewsapp.Home.di.HomeViewModel
import com.alpha.dailynewsapp.PreferencesInfo.data.InfoApi
import com.alpha.dailynewsapp.PreferencesInfo.domain.repository.InfoRepository
import com.alpha.dailynewsapp.Report.data.ReportsApi
import com.alpha.dailynewsapp.Report.di.ReportsViewModel
import com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.security.SecureRandom
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

val networkModule = module {

    single {
        // OkHttpClient
        val trustAllCerts = arrayOf<TrustManager>(
            object : X509TrustManager {
                override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {}
                override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}
                override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
            }
        )

        val sslContext = SSLContext.getInstance("SSL").apply {
            init(null, trustAllCerts, SecureRandom())
        }

        OkHttpClient.Builder()
            .sslSocketFactory(sslContext.socketFactory, trustAllCerts[0] as X509TrustManager)
            .hostnameVerifier { _, _ -> true }
            .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
            .connectTimeout(90, TimeUnit.SECONDS)
            .writeTimeout(90, TimeUnit.SECONDS)
            .readTimeout(90, TimeUnit.SECONDS)
            .build()
    }

    single {
        // Retrofit
        Retrofit.Builder()
            .baseUrl("https://api.spaceflightnewsapi.net/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(get())
            .build()
    }
}


val interfaceModule = module {

    single { get<Retrofit>().create(ArticlesInterface::class.java) }
    single { get<Retrofit>().create(BlogApi::class.java) }
    single { get<Retrofit>().create(ReportsApi::class.java) }



    single { get<Retrofit>().create(ArticlesDetailsApi::class.java) }
    single { get<Retrofit>().create(BlogsDetailsApi::class.java) }
    single { get<Retrofit>().create(ReportDetailsApi::class.java) }


    single { get<Retrofit>().create(InfoApi::class.java) }
}


val repositoryModule = module {
    single { ArticlesRepository(get() , get()) } // inject AuthApi here
    single { BlogApiRepository(get()) } // inject AuthApi here
    single { ReportApiRepository(get()) } // inject AuthApi here



    single { ArticlesDetailsRepository(get()) } // inject AuthApi here
    single { BlogApiDetailsRepository(get()) } // inject AuthApi here
    single { ReportApiDetailsRepository(get()) } // inject AuthApi here


    single { InfoRepository(get()) } // inject AuthApi here
}


val apiViewModelsModule = module {
    viewModel {
        ArticlesViewModel( get() , get())
    }
    viewModel {
        BlogApiViewModel(get() , get())
    }
    viewModel {
        ReportsViewModel(get() , get())
    }
}


val databaseModule = module {

    single {
        Room.databaseBuilder(
            get<Context>(),
            AppDatabase::class.java,
            "daily_news_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    single { get<AppDatabase>().savedItemDao() }
    single { get<AppDatabase>().newsPreferenceDao() }   // NEW
    single { get<AppDatabase>().articleDao() }   // NEW
}


val dbRepository = module {
    single { SavedRepository(get()) }
    single { PreferenceRepository(get()) }
}

val dbNewsModule = module {
    viewModel {
        SavedViewModel(get())
    }
}

val homeModule = module {
    viewModel {
        HomeViewModel(
           get(),get(),get(), get()
        )
    }
}
val detailsModule = module {
    viewModel {
        DetailsViewModel(
            get(), get(), get()
        )
    }
}

val infoModule = module {
    viewModel {
        InfoViewModel(
            get(),
            get()
        )
    }
}

