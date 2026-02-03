package com.alpha.dailynewsapp.AppNavigation;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r\u00a8\u0006\u000e\u00c0\u0006\u0003"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "", "SplashScreen", "MainScreen", "ViewAllScreen", "SavedItemsScreen", "NewsPreferencesScreen", "DetailsScreen", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$DetailsScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$MainScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$NewsPreferencesScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$SavedItemsScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$SplashScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$ViewAllScreen;", "app_debug"})
public abstract interface Screen {
    
    @kotlinx.serialization.Serializable()
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\tH\u00c6\u0003J=\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\tH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 "}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$DetailsScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "ids", "", "", "types", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Type;", "startIndex", "navKey", "", "<init>", "(Ljava/util/List;Ljava/util/List;ILjava/lang/String;)V", "getIds", "()Ljava/util/List;", "getTypes", "getStartIndex", "()I", "getNavKey", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "$serializer", "Companion", "app_debug"})
    public static final class DetailsScreen implements com.alpha.dailynewsapp.AppNavigation.Screen {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.Integer> ids = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> types = null;
        private final int startIndex = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String navKey = null;
        @org.jetbrains.annotations.NotNull()
        public static final com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen.Companion Companion = null;
        
        public DetailsScreen(@org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Integer> ids, @org.jetbrains.annotations.NotNull()
        java.util.List<? extends com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> types, int startIndex, @org.jetbrains.annotations.NotNull()
        java.lang.String navKey) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Integer> getIds() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> getTypes() {
            return null;
        }
        
        public final int getStartIndex() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getNavKey() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Integer> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen copy(@org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Integer> ids, @org.jetbrains.annotations.NotNull()
        java.util.List<? extends com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> types, int startIndex, @org.jetbrains.annotations.NotNull()
        java.lang.String navKey) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"}, d2 = {"com/alpha/dailynewsapp/AppNavigation/Screen.DetailsScreen.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$DetailsScreen;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_debug"})
        @java.lang.Deprecated()
        public static final class $serializer implements kotlinx.serialization.internal.GeneratedSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen> {
            @org.jetbrains.annotations.NotNull()
            public static final com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen.$serializer INSTANCE = null;
            @org.jetbrains.annotations.NotNull()
            private static final kotlinx.serialization.descriptors.SerialDescriptor descriptor = null;
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public final kotlinx.serialization.KSerializer<?>[] childSerializers() {
                return null;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public final com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen deserialize(@org.jetbrains.annotations.NotNull()
            kotlinx.serialization.encoding.Decoder decoder) {
                return null;
            }
            
            @java.lang.Override()
            public final void serialize(@org.jetbrains.annotations.NotNull()
            kotlinx.serialization.encoding.Encoder encoder, @org.jetbrains.annotations.NotNull()
            com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen value) {
            }
            
            private $serializer() {
                super();
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public final kotlinx.serialization.descriptors.SerialDescriptor getDescriptor() {
                return null;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public kotlinx.serialization.KSerializer<?>[] typeParametersSerializers() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$DetailsScreen$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen$DetailsScreen;", "app_debug"})
        public static final class Companion {
            
            @org.jetbrains.annotations.NotNull()
            public final kotlinx.serialization.KSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.DetailsScreen> serializer() {
                return null;
            }
            
            private Companion() {
                super();
            }
        }
    }
    
    @kotlinx.serialization.Serializable()
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\b\u001a\u00020\tH\u00d6\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rH\u00d6\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$MainScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_debug"})
    public static final class MainScreen implements com.alpha.dailynewsapp.AppNavigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.alpha.dailynewsapp.AppNavigation.Screen.MainScreen INSTANCE = null;
        
        private MainScreen() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.MainScreen> serializer() {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlinx.serialization.Serializable()
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\b\u001a\u00020\tH\u00d6\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rH\u00d6\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$NewsPreferencesScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_debug"})
    public static final class NewsPreferencesScreen implements com.alpha.dailynewsapp.AppNavigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.alpha.dailynewsapp.AppNavigation.Screen.NewsPreferencesScreen INSTANCE = null;
        
        private NewsPreferencesScreen() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.NewsPreferencesScreen> serializer() {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlinx.serialization.Serializable()
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\b\u001a\u00020\tH\u00d6\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rH\u00d6\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$SavedItemsScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_debug"})
    public static final class SavedItemsScreen implements com.alpha.dailynewsapp.AppNavigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.alpha.dailynewsapp.AppNavigation.Screen.SavedItemsScreen INSTANCE = null;
        
        private SavedItemsScreen() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.SavedItemsScreen> serializer() {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlinx.serialization.Serializable()
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\b\u001a\u00020\tH\u00d6\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rH\u00d6\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$SplashScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_debug"})
    public static final class SplashScreen implements com.alpha.dailynewsapp.AppNavigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.alpha.dailynewsapp.AppNavigation.Screen.SplashScreen INSTANCE = null;
        
        private SplashScreen() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.SplashScreen> serializer() {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlinx.serialization.Serializable()
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\b\u001a\u00020\tH\u00d6\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rH\u00d6\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/alpha/dailynewsapp/AppNavigation/Screen$ViewAllScreen;", "Lcom/alpha/dailynewsapp/AppNavigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_debug"})
    public static final class ViewAllScreen implements com.alpha.dailynewsapp.AppNavigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.alpha.dailynewsapp.AppNavigation.Screen.ViewAllScreen INSTANCE = null;
        
        private ViewAllScreen() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.alpha.dailynewsapp.AppNavigation.Screen.ViewAllScreen> serializer() {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}