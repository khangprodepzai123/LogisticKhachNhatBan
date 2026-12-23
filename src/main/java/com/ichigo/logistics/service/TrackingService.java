package com.ichigo.logistics.service;

import com.ichigo.logistics.model.Shipment;
import com.ichigo.logistics.model.TrackingEvent;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Provides simple in-memory shipment lookup for the tracking module.
 */
@Service
public class TrackingService {

    private final Map<String, Shipment> shipments = new LinkedHashMap<>();

    public TrackingService() {
        register(new Shipment(
                "ICH-2026-0001",
                "配達完了",
                "東京都品川区（品川ロジスティクスセンター）",
                "大阪府大阪市住之江区",
                "2026-12-20 14:00",
                List.of(
                        new TrackingEvent("2026-12-19 09:15", "品川ロジスティクスセンター", "集荷済み", "お荷物をお預かりしました。"),
                        new TrackingEvent("2026-12-19 18:40", "東名高速 幹線輸送", "輸送中", "関西ハブセンターへ向けて出発しました。"),
                        new TrackingEvent("2026-12-20 06:20", "関西ハブセンター", "拠点通過", "到着・仕分け作業が完了しました。"),
                        new TrackingEvent("2026-12-20 09:30", "大阪市住之江区", "配達中", "担当ドライバーが配達に向かっています。"),
                        new TrackingEvent("2026-12-20 13:42", "大阪府大阪市住之江区", "配達完了", "お客様へお渡し完了しました。")
                )
        ));

        register(new Shipment(
                "ICH-2026-0002",
                "輸送中",
                "愛知県名古屋市（名古屋中部センター）",
                "福岡県福岡市東区",
                "2026-12-24 18:00",
                List.of(
                        new TrackingEvent("2026-12-22 10:05", "名古屋中部センター", "集荷済み", "冷蔵便（定温管理）として受付しました。"),
                        new TrackingEvent("2026-12-22 21:30", "名古屋中部センター", "輸送中", "九州コールドセンター行きの幹線便へ積み込みました。"),
                        new TrackingEvent("2026-12-23 07:15", "広島中継拠点", "拠点通過", "温度異常なし・通過確認済み。")
                )
        ));

        register(new Shipment(
                "ICH-2026-0003",
                "配達中",
                "神奈川県横浜市（横浜コールドセンター）",
                "東京都渋谷区",
                "2026-12-23 12:00",
                List.of(
                        new TrackingEvent("2026-12-22 15:20", "横浜コールドセンター", "集荷済み", "お荷物を引き受けました。"),
                        new TrackingEvent("2026-12-23 05:10", "品川ロジスティクスセンター", "拠点通過", "渋谷エリア配送ルートへ仕分け完了。"),
                        new TrackingEvent("2026-12-23 08:45", "東京都渋谷区", "配達中", "EV配送車にて配達中です。")
                )
        ));
    }

    private void register(Shipment shipment) {
        shipments.put(shipment.getTrackingNumber(), shipment);
    }

    public Optional<Shipment> findByTrackingNumber(String trackingNumber) {
        if (trackingNumber == null) {
            return Optional.empty();
        }
        String normalized = trackingNumber.trim().toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(shipments.get(normalized));
    }

    public List<String> getSampleTrackingNumbers() {
        return List.copyOf(shipments.keySet());
    }
}
