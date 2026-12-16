// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
/** Converts yfin results into DFLib data frames. */
@SuppressWarnings("requires-automatic")
module io.github.andreygrigoriev.yfin.dflib {
    requires transitive io.github.andreygrigoriev.yfin;
    requires transitive dflib;
    requires static org.jspecify;

    exports io.github.andreygrigoriev.yfin.dflib;
}
