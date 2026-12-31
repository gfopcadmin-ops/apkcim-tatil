package com.apkcim.tatil;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apkcim.uikit.Ui;

import java.util.Calendar;

/**
 * Resmî Tatiller — Türkiye 2026 ve 2027 resmî tatil günleri (14 tam gün + arife yarım günleri),
 * yaklaşan tatile kalan gün sayısı. APKCIM, com.apkcim.tatil. Çevrimdışı, reklamsız.
 */
public class MainActivity extends Activity {
    private static final int C1 = 0xFFD62839, C2 = 0xFFF0544F;
    private static final int DARK = 0xFF102A33, GOLD = 0xFFFFC857;

    // {yıl, ay, gün, tür, ad}  tür: 0 = tam gün, 1 = yarım gün (arife, 13:00)
    private static final Object[][] H = {
        {2026, 1, 1, 0, "Yılbaşı"},
        {2026, 3, 19, 1, "Ramazan Bayramı arifesi"},
        {2026, 3, 20, 0, "Ramazan Bayramı · 1. gün"},
        {2026, 3, 21, 0, "Ramazan Bayramı · 2. gün"},
        {2026, 3, 22, 0, "Ramazan Bayramı · 3. gün"},
        {2026, 4, 23, 0, "Ulusal Egemenlik ve Çocuk Bayramı"},
        {2026, 5, 1, 0, "Emek ve Dayanışma Günü"},
        {2026, 5, 19, 0, "Atatürk'ü Anma, Gençlik ve Spor Bayramı"},
        {2026, 5, 26, 1, "Kurban Bayramı arifesi"},
        {2026, 5, 27, 0, "Kurban Bayramı · 1. gün"},
        {2026, 5, 28, 0, "Kurban Bayramı · 2. gün"},
        {2026, 5, 29, 0, "Kurban Bayramı · 3. gün"},
        {2026, 5, 30, 0, "Kurban Bayramı · 4. gün"},
        {2026, 7, 15, 0, "Demokrasi ve Millî Birlik Günü"},
        {2026, 8, 30, 0, "Zafer Bayramı"},
        {2026, 10, 28, 1, "Cumhuriyet Bayramı arifesi"},
        {2026, 10, 29, 0, "Cumhuriyet Bayramı"},
        {2027, 1, 1, 0, "Yılbaşı"},
        {2027, 3, 8, 1, "Ramazan Bayramı arifesi"},
        {2027, 3, 9, 0, "Ramazan Bayramı · 1. gün"},
        {2027, 3, 10, 0, "Ramazan Bayramı · 2. gün"},
        {2027, 3, 11, 0, "Ramazan Bayramı · 3. gün"},
        {2027, 4, 23, 0, "Ulusal Egemenlik ve Çocuk Bayramı"},
        {2027, 5, 1, 0, "Emek ve Dayanışma Günü"},
        {2027, 5, 15, 1, "Kurban Bayramı arifesi"},
        {2027, 5, 16, 0, "Kurban Bayramı · 1. gün"},
        {2027, 5, 17, 0, "Kurban Bayramı · 2. gün"},
        {2027, 5, 18, 0, "Kurban Bayramı · 3. gün"},
        {2027, 5, 19, 0, "Kurban Bayramı · 4. gün · Atatürk'ü Anma, Gençlik ve Spor Bayramı"},
        {2027, 7, 15, 0, "Demokrasi ve Millî Birlik Günü"},
        {2027, 8, 30, 0, "Zafer Bayramı"},
        {2027, 10, 28, 1, "Cumhuriyet Bayramı arifesi"},
        {2027, 10, 29, 0, "Cumhuriyet Bayramı"},
    };
    private static final String[] GUN = {"Pazar", "Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi"};
    private static final String[] AY = {"Ocak", "Şubat", "Mart", "Nisan", "Mayıs", "Haziran", "Temmuz", "Ağustos", "Eylül", "Ekim", "Kasım", "Aralık"};

    private Ui ui;
    private LinearLayout list, nextBox;
    private final TextView[] ytabs = new TextView[2];
    private int year = 2026;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        ui = new Ui(this);
        ui.statusBar(C1);
        Calendar now = Calendar.getInstance();
        if (now.get(Calendar.YEAR) >= 2027) year = 2027;
        LinearLayout root = ui.col();
        root.addView(ui.hero("APKCIM · Takvim", "Resmî Tatiller 2026 – 2027",
                "Türkiye'deki resmî tatil günleri, haftanın günüyle birlikte. Yaklaşan tatile kaç gün kaldığını da gösterir.", C1, C2));
        LinearLayout body = ui.body();
        root.addView(body);

        nextBox = ui.col();
        body.addView(nextBox);

        LinearLayout tr = ui.row();
        String[] ts = {"2026", "2027"};
        for (int i = 0; i < 2; i++) {
            final int idx = i;
            TextView c = ui.chip(ts[i], (idx == 0) == (year == 2026), ui.kirmizi);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { year = idx == 0 ? 2026 : 2027; paintTabs(); buildList(); } });
            ytabs[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            tr.addView(c, lp);
        }
        body.addView(tr, ui.match(4));

        list = ui.col();
        body.addView(list);

        LinearLayout rules = ui.card();
        rules.addView(ui.tv("Bilmeniz gerekenler", 16, ui.ink, true));
        rules.addView(ui.tv("Tatiller 2429 sayılı Ulusal Bayram ve Genel Tatiller Hakkında Kanun'a göre belirlenir: 14 tam gün resmî tatil vardır. Ramazan ve Kurban Bayramı arifeleri ile 28 Ekim yarım gün (13.00'ten itibaren) tatildir. Türkiye'de hafta sonuna denk gelen tatil için telafi izni yoktur. Dinî bayram tarihleri Diyanet İşleri Başkanlığı'nın takvimine göredir; 2027 tarihleri Resmî Gazete'de yayımlanan listeye göre bu uygulamaya işlenmiştir.", 12.5f, ui.muted, false), ui.match(8));
        body.addView(rules);

        setContentView(ui.scroll(root));
        paintTabs();
        buildList();
        buildNext();
    }

    private void paintTabs() {
        for (int i = 0; i < 2; i++) {
            boolean on = (i == 0 && year == 2026) || (i == 1 && year == 2027);
            ytabs[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            ytabs[i].setBackground(on ? ui.rd(ui.kirmizi, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            ytabs[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
    }

    private static Calendar cal(int y, int m, int d) {
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(y, m - 1, d, 0, 0, 0);
        return c;
    }

    private void buildNext() {
        nextBox.removeAllViews();
        Calendar today = Calendar.getInstance();
        today.set(Calendar.HOUR_OF_DAY, 0); today.set(Calendar.MINUTE, 0); today.set(Calendar.SECOND, 0); today.set(Calendar.MILLISECOND, 0);
        long t0 = today.getTimeInMillis();
        for (Object[] h : H) {
            int y = (Integer) h[0], m = (Integer) h[1], d = (Integer) h[2];
            if ((Integer) h[3] == 1) continue; // yarım günleri atla
            Calendar c = cal(y, m, d);
            long diff = Math.round((c.getTimeInMillis() - t0) / 86400000.0);
            if (diff >= 0) {
                LinearLayout p = ui.panel(DARK, 24, 16);
                p.setLayoutParams(ui.match(14));
                p.addView(ui.tv("YAKLAŞAN RESMÎ TATİL", 11, 0xFFB9CBD0, true));
                String when = diff == 0 ? "Bugün" : (diff == 1 ? "Yarın" : diff + " gün sonra");
                p.addView(ui.tv((String) h[4], 19, 0xFFFFFFFF, true), ui.match(4));
                p.addView(ui.tv(d + " " + AY[m - 1] + " " + y + " · " + GUN[c.get(Calendar.DAY_OF_WEEK) - 1], 13, 0xFFFFC857, true), ui.match(2));
                p.addView(ui.tv(when, 26, GOLD, true), ui.match(8));
                nextBox.addView(p);
                return;
            }
        }
    }

    private void buildList() {
        list.removeAllViews();
        int i = 0;
        while (i < H.length) {
            Object[] h = H[i];
            if ((Integer) h[0] != year) { i++; continue; }
            int m = (Integer) h[1];
            LinearLayout card = ui.card();
            card.addView(ui.tv(AY[m - 1] + " " + year, 15.5f, ui.kirmizi, true), ui.match(0));
            while (i < H.length && (Integer) H[i][0] == year && (Integer) H[i][1] == m) {
                Object[] e = H[i];
                int d = (Integer) e[2], tur = (Integer) e[3];
                Calendar c = cal(year, m, d);
                String wd = GUN[c.get(Calendar.DAY_OF_WEEK) - 1];
                LinearLayout row = ui.row();
                row.setPadding(0, ui.dp(8), 0, ui.dp(8));
                TextView day = ui.tv(String.format("%02d", d), 20, ui.ink, true);
                day.setMinWidth(ui.dp(40));
                row.addView(day);
                LinearLayout mid = ui.col();
                mid.addView(ui.tv((String) e[4], 14, ui.ink, true));
                mid.addView(ui.tv(wd + (tur == 1 ? " · yarım gün (13.00)" : ""), 12, ui.muted, false));
                row.addView(mid, ui.weight(1f));
                if (tur == 0 && (wd.equals("Cumartesi") || wd.equals("Pazar"))) {
                    TextView t = ui.tv("hafta sonu", 11, ui.muted, true);
                    row.addView(t);
                } else if (tur == 1) {
                    TextView t = ui.tv("yarım", 11, ui.kirmizi, true);
                    row.addView(t);
                }
                card.addView(row);
                i++;
            }
            list.addView(card);
        }
    }
}
