package com.ichigo.logistics.service;

import com.ichigo.logistics.model.CompanyMetric;
import com.ichigo.logistics.model.CompanyMilestone;
import com.ichigo.logistics.model.CompanyProfileItem;
import com.ichigo.logistics.model.OfficeLocation;
import com.ichigo.logistics.model.ServiceItem;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Provides corporate introduction data for Ichigo Logistics Co., Ltd.
 * Code identifiers are in English while customer-facing content is written in Japanese.
 */
@Service
public class CompanyProfileService {

    public String getCompanyNameJa() {
        return "株式会社いちご物流";
    }

    public String getCompanyNameEn() {
        return "ICHIGO LOGISTICS Co., Ltd.";
    }

    public List<CompanyMetric> getKeyMetrics() {
        return List.of(
                new CompanyMetric("2004", "年創業", "20年以上の国内物流実績"),
                new CompanyMetric("18", "拠点", "北海道から九州まで全国ネットワーク"),
                new CompanyMetric("320", "台", "温度管理車・EV車両を含む自社保有車両"),
                new CompanyMetric("99.6", "%", "年間定時配送達成率（2025年度実績）")
        );
    }

    public List<ServiceItem> getCoreServices() {
        return List.of(
                new ServiceItem(
                        "01",
                        "幹線輸送・チャーター便",
                        "TRUNK LINE & CHARTER",
                        "東京・大阪・名古屋・福岡を結ぶ定期幹線輸送と、お客様のご要望に応じた専用チャーター便を展開しています。",
                        List.of("24時間365日の運行管理体制", "GPSによるリアルタイム車両追跡", "精密機器・重量物にも対応")
                ),
                new ServiceItem(
                        "02",
                        "低温・定温物流（コールドチェーン）",
                        "COLD CHAIN LOGISTICS",
                        "生鮮食品や医薬品など、厳格な温度管理が求められる貨物を最適温度のまま全国へお届けします。",
                        List.of("冷蔵・冷凍・定温の3温度帯に対応", "庫内・車内温度の常時モニタリング", "HACCP基準に準拠した衛生管理")
                ),
                new ServiceItem(
                        "03",
                        "倉庫保管・3PLソリューション",
                        "WAREHOUSING & 3PL",
                        "入出庫、在庫管理、流通加工から配送手配までを一貫して受託し、お客様のサプライチェーンを最適化します。",
                        List.of("WMS（倉庫管理システム）による精緻な在庫管理", "検品・ピッキング・梱包のワンストップ対応", "季節波動に合わせた柔軟なスペース設計")
                ),
                new ServiceItem(
                        "04",
                        "ラストワンマイル配送",
                        "LAST-MILE DELIVERY",
                        "都市部を中心とした高密度配送網により、法人向け・個人向け双方の最終拠点配送を迅速かつ丁寧に行います。",
                        List.of("時間指定配送・即日配送に対応", "EV配送車の積極導入による環境配慮", "専任ドライバーによる高品質な接客")
                )
        );
    }

    public List<CompanyMilestone> getHistoryMilestones() {
        return List.of(
                new CompanyMilestone(
                        "2004",
                        "4月",
                        "有限会社いちご運送として東京都大田区に設立",
                        "車両5台からスタートし、首都圏の青果・食品配送を中心に事業を開始。「一期一会」の精神を社名に込め、一つひとつの荷物を誠実に届ける姿勢を確立しました。"
                ),
                new CompanyMilestone(
                        "2008",
                        "9月",
                        "株式会社いちご物流へ組織変更・社名変更",
                        "一般貨物自動車運送事業の拡充に伴い株式会社へ改組。首都圏以外の法人顧客との取引拡大を進めました。"
                ),
                new CompanyMilestone(
                        "2012",
                        "6月",
                        "品川物流センターを開設し、3PL事業へ本格参入",
                        "延床面積8,000㎡の自社倉庫を稼働。保管・流通加工・配送を一体化した3PLソリューションの提供を開始しました。"
                ),
                new CompanyMilestone(
                        "2015",
                        "10月",
                        "関西支社（大阪府）および中部営業所（愛知県）を新設",
                        "東名阪を結ぶ自社幹線ネットワークを構築し、翌日配送エリアを大幅に拡大しました。"
                ),
                new CompanyMilestone(
                        "2018",
                        "3月",
                        "Gマーク（安全性優良事業所）およびグリーン経営認証を取得",
                        "安全運行と環境負荷低減への取り組みが評価され、全主要拠点での認証取得を達成しました。"
                ),
                new CompanyMilestone(
                        "2021",
                        "7月",
                        "次世代コールドチェーンセンター（横浜・福岡）を稼働",
                        "3温度帯対応の最新鋭物流施設を整備し、食品・医薬品物流の受け入れ能力を従来比2倍に増強しました。"
                ),
                new CompanyMilestone(
                        "2024",
                        "4月",
                        "創業20周年を迎え、全国18拠点体制・保有車両300台を突破",
                        "北海道・東北エリアへの拠点拡充を完了し、全国規模の一貫物流パートナーとしての基盤を確立しました。"
                ),
                new CompanyMilestone(
                        "2026",
                        "2月",
                        "脱炭素推進プロジェクト「ICHIGO GREEN 2030」始動",
                        "都市部配送向けの小型EVトラック45台を追加導入し、太陽光発電併設型倉庫の運用を開始しました。"
                )
        );
    }

    public List<CompanyProfileItem> getCorporateOverview() {
        return List.of(
                new CompanyProfileItem("商号", "株式会社いちご物流（ICHIGO LOGISTICS Co., Ltd.）"),
                new CompanyProfileItem("設立", "2004年4月1日"),
                new CompanyProfileItem("資本金", "3億5,000万円"),
                new CompanyProfileItem("代表取締役", "高橋 誠一郎（Seiichiro Takahashi）"),
                new CompanyProfileItem("従業員数", "640名（グループ合計・2026年時点）"),
                new CompanyProfileItem("本社所在地", "〒140-0002 東京都品川区東品川2-4-12 いちご品川ロジスティクスビル"),
                new CompanyProfileItem("事業内容", "一般貨物自動車運送事業 / 貨物利用運送事業 / 倉庫業 / 3PL事業 / コールドチェーン物流"),
                new CompanyProfileItem("主要許認可・認証", "Gマーク（安全性優良事業所） / グリーン経営認証 / ISO 9001 / プライバシーマーク"),
                new CompanyProfileItem("主要取引銀行", "みずほ銀行 / 三菱UFJ銀行 / 三井住友銀行")
        );
    }

    public List<OfficeLocation> getMajorOffices() {
        return List.of(
                new OfficeLocation(
                        "東京本社・品川ロジスティクスセンター",
                        "本社 / 関東統括拠点",
                        "〒140-0002",
                        "東京都品川区東品川2-4-12",
                        "03-5555-0140",
                        "平日 8:30 - 18:00（運行管理室は24時間対応）"
                ),
                new OfficeLocation(
                        "大阪支社・関西ハブセンター",
                        "関西統括拠点",
                        "〒559-0034",
                        "大阪府大阪市住之江区南港北1-18-5",
                        "06-6666-0250",
                        "平日 8:30 - 18:00（荷受・出荷は24時間稼働）"
                ),
                new OfficeLocation(
                        "名古屋中部センター",
                        "中部エリア拠点",
                        "〒455-0848",
                        "愛知県名古屋市港区金城ふ頭3-9-2",
                        "052-777-0360",
                        "平日 8:30 - 18:00"
                ),
                new OfficeLocation(
                        "福岡九州コールドセンター",
                        "九州エリア拠点（低温物流対応）",
                        "〒813-0019",
                        "福岡県福岡市東区みなと香椎2-11-8",
                        "092-888-0470",
                        "年中無休 6:00 - 22:00"
                )
        );
    }
}
