/* =====================================================

ダイスモンスターズ 初期マスタデータ

内容
・element_master
・tag_master
・status_master
・skill_master
・item_master
・shop
・gacha_master

登録データ
・属性マスタ
・タグマスタ
・状態異常マスタ
・スキルマスタ
・アイテムマスタ
・ショップ販売情報
・ガチャマスタ

作成日 : 2026/06

===================================================== */

INSERT INTO element_master
(element_name)
VALUES
('無属性'),
('火'),
('水'),
('木');

-- --------------------------------------------------

INSERT INTO tag_master
(tag_name, tag_code)
VALUES
('攻撃', 1),
('回復', 2),
('状態異常', 3),
('失敗', 4),
('自爆', 5);

-- --------------------------------------------------

INSERT INTO status_master
(status_name)
VALUES
('なし'),
('毒'),
('凍結');

-- --------------------------------------------------

INSERT INTO skill_master
(skill_name, skill_effect)
VALUES
('なし','何も起きない。'),
('かいふく','HPを50%回復する！'),
('怒り','次の攻撃の威力2倍！'),
('クリア','状態異常を回復する！'),
('俊足','2回行動できる！');

-- --------------------------------------------------

INSERT INTO item_master
(item_name, item_type, item_effect, rarity, sell_price, item_exp)
VALUES
('進化の石', 'evolution', 'モンスターの進化時に必要', 1, 500, NULL),
('肉', 'exp', 'モンスターに経験値を与える', 1, 50, 100),
('装備ガチャ券', 'gacha', 'ガチャを1回引ける', 1, 100, NULL),
('シャトーブリアン', 'exp', 'モンスターに大量の経験値を与える', 2, 500, 1000),
('モンスターガチャ券', 'gacha', 'ガチャを1回引ける', 1, 100, NULL);

-- --------------------------------------------------

INSERT INTO shop
(itemID, price)
VALUES
(1, 1000),
(2, 100),
(3, 1000),
(4, 1000),
(5, 1000);

-- --------------------------------------------------

INSERT INTO gacha_master
(gacha_name, cost_gold, start_date, end_date)
VALUES
('シングルガチャ', 1000, NULL, NULL),
('10連ガチャ', 10000, NULL, NULL);
