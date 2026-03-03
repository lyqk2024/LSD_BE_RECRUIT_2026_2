# 初始化SQL

```sql

-- ---------------------------------------------------
-- 塔卫二前哨基地：自动化基建管理与干员调度系统初始化脚本
-- 归属部门：终末地工业协议回收部
-- ---------------------------------------------------

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 1. 部署干员表 (operator)
-- ----------------------------
DROP TABLE IF EXISTS `operator`;
CREATE TABLE `operator`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '干员代号',
  `profession` varchar(50) NOT NULL COMMENT '职业 (如：先锋、近卫、辅助等)',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '干员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 录入初始干员档案
-- ----------------------------
INSERT INTO `operator` VALUES (1, '佩丽卡', '术士');
INSERT INTO `operator` VALUES (2, '陈千语', '近卫');
INSERT INTO `operator` VALUES (3, '洁尔佩塔', '辅助');
INSERT INTO `operator` VALUES (4, '莱万汀', '突击'); -- 暂无分配设施，用于测试空集合映射

-- ----------------------------
-- 2. 部署基建设施表 (facility)
-- ----------------------------
DROP TABLE IF EXISTS `facility`;
CREATE TABLE `facility`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(100) NOT NULL COMMENT '设施名称',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态：0-停机, 1-运转中',
  `operator_id` bigint(20) NULL DEFAULT NULL COMMENT '当前维护干员ID (外键)',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_operator_id`(`operator_id`) USING BTREE,
  CONSTRAINT `fk_operator_id` FOREIGN KEY (`operator_id`) REFERENCES `operator` (`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '基建设施表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 录入初始设施运行状态
-- ----------------------------
INSERT INTO `facility` VALUES (101, '控制中枢', 1, 1);
INSERT INTO `facility` VALUES (102, '会客室', 0, 1);
INSERT INTO `facility` VALUES (103, '制造站 01', 1, 2);
INSERT INTO `facility` VALUES (104, '种植室 01', 1, 3);
INSERT INTO `facility` VALUES (105, '制造站 02', 0, NULL);

SET FOREIGN_KEY_CHECKS = 1;

-- 初始化协议执行完毕。祝各位新干员考核顺利！
```

