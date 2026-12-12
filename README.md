# 修水传统 · Tradition Xiushui

一个基于 **Fabric** 的 Minecraft 模组，把江西修水（九江）一带的传统食物与手工器具搬进游戏：栽芋头、种红薯、磨花生、煮豆浆、点豆腐、蒸哨子、泡菊花茶。

- 模组 ID：`tradition-xiushui`
- 作者：DoraDora
- 许可证：CC0-1.0
- 目标版本：Minecraft **1.20.1** / Java **17** / Fabric

---

## 下载

直接从 [Releases](https://github.com/doradoragod/tradition-xiushui/releases) 下载最新版本的 `tradition-xiushui-<版本>.jar`：

- 最新试用版：[v1.0.0](https://github.com/doradoragod/tradition-xiushui/releases/tag/v1.0.0)
- 直链：`https://github.com/doradoragod/tradition-xiushui/releases/download/v1.0.0/tradition-xiushui-1.0.0.jar`

## 环境要求

| 依赖 | 版本 |
| --- | --- |
| Minecraft | 1.20.1 |
| Fabric Loader | ≥ 0.16.14 |
| Fabric API | 0.92.6+1.20.1（必需） |
| Java | 17 及以上 |
| JEI | 15.20.0.112（可选，装了就显示豆腐机配方） |

## 安装

1. 安装对应版本的 Fabric Loader。
2. 从 [Releases](https://github.com/doradoragod/tradition-xiushui/releases) 下载 `tradition-xiushui-1.0.0.jar`，和 `fabric-api` 一起放进 `.minecraft/mods/`。
3. 启动游戏，创造模式物品栏的「修水传统」页签里就能找到全部内容。
4. 可选：再放入 JEI，可在 JEI 中查看豆腐机的加工配方、耗时与单桶水可用次数。

---

## 内容一览

### 方块

| 方块 | 说明 |
| --- | --- |
| 芋头 / 红薯 / 花生 / 大豆（作物） | 4 种 7 段生长作物，成熟后收获，可右键重新种植 |
| 石磨 `stone_mill` | 放入原料后右键推动磨盘 4 次，磨出粉末或碎粒 |
| 铁锅 `iron_pot` | 可注水或花生油，右键 4 次推进加工，取出成品后锅自动清空 |
| 蒸笼 `steamer` | 9 口份量（`bites` 0–8），吃完后掉落空蒸笼可重复使用 |
| 修水人超绝豆腐制作机 `xiushui_ren` | 5 槽机器（大豆/水/史莱姆/燃料/产出），400 tick 产 2 块豆腐，1 桶水可用 16 次 |
| 菊花茶杯 `chrysanthemum_tea_cup` / 咸菊花茶杯 `salty_chrysanthemum_tea_cup` | 可放置的茶杯，4 种饮用状态 |

### 物品

**作物与食材**：芋头、红薯、熟芋头、大豆、花生、花生碎、小麦面粉、红薯粉

**半成品**：芋头面团、芋头小面团、红薯面团、豆渣类中间物、豆浆、花生油、野生狗奶

**成品食物**：修水哨子、红薯哨子、生哨子、CoCo 奶茶、豆腐、整颗菊花茶、咸菊花茶、腌制菊花

**工具/容器**：蒸笼物品、空蒸笼、野狗奶桶

---

## 玩法流程

```
芋头 ──熔炉──> 熟芋头 ──合成──> 芋头面团 ──合成──> 生哨子 ──熔炉──> 修水哨子
红薯 ──石磨──> 红薯粉 ──合成──> 红薯面团 ──合成──> 红薯哨子
小麦 ──石磨──> 小麦面粉
花生 ──石磨──> 花生碎
花生 ──铁锅（花生油）──> 花生油
大豆 ──铁锅（水）──> 豆腐 ×2
大豆 + 水桶 + 史莱姆球 + 燃料 ──豆腐机──> 豆腐 ×2
野狗 ──挤奶──> 野生狗奶
```

- **石磨**：手持原料右键放入，随后右键推动磨盘 4 次（`grind` 0→4），进度满后产出。可磨：红薯→红薯粉、小麦→小麦面粉、花生→花生碎。产物槽满时会停止接受新原料。
- **铁锅**：空锅时右键注入水（消耗水桶留下空桶）或花生油。注水后放入大豆，再右键 4 次推进 `progress`，满档取出 **2 块豆腐**；注油后放入花生，同样推进 4 次取出 **1 份花生油**。取走成品后锅清空，需重新注液。
- **蒸笼**：放置时已装满哨子，右键吃一口（共 8 口，提供哨子的饱食度与状态效果），第 9 次右键会掉落空蒸笼并移除方块。
- **豆腐机**：GUI 内 5 个槽位——大豆、水桶、史莱姆球、燃料、产出。三样原料齐备且有燃料时自动加工，每 400 tick（20 秒）消耗 1 大豆 + 1 史莱姆球并推进一次水桶计数，产出 2 块豆腐；同一桶水用满 16 次后变成空桶。支持熔炉类燃料与岩浆桶（岩浆桶会退成空桶）。

---

### 食物与效果

| 食物 | 效果 |
| --- | --- |
| 修水哨子 / 红薯哨子 | 饥饿值 14、饱和度 0.7；生命恢复 10s、抗性提升 10s、速度 10s、生命提升 200s |
| 豆腐 | 使用熟牛肉的食物属性 |
| 野生狗奶 | 饮用后获得生命恢复 |
| CoCo 奶茶 | 使用金苹果的食物属性 |

茶杯共 4 个饮用状态（`sips` 0–3），喝完后打碎会留下玻璃瓶。

---

## 从源码构建

需要 JDK 17 或更高版本。

```bash
git clone https://github.com/doradoragod/tradition-xiushui.git
cd tradition-xiushui
./gradlew build          # Windows: gradlew.bat build
```

产物位于 `build/libs/`：

- `tradition-xiushui-1.0.0.jar` —— 装进游戏的模组本体
- `tradition-xiushui-1.0.0-sources.jar` —— 源码包

### 开发常用命令

```bash
./gradlew runClient      # 启动带模组的客户端
./gradlew runServer      # 启动带模组的服务端
./gradlew runDatagen     # 重新生成配方、模型、语言文件、战利品表
```

数据生成器（`TraditionXiushuiDataGenerator`）会写出：

- `assets/tradition-xiushui/`：blockstates、block/item 模型、中英文语言文件
- `data/tradition-xiushui/`：recipes、loot_tables、tags

> 修改配方或语言后请跑一次 `runDatagen`，否则游戏内看到的仍是旧数据。

---

## 项目结构

```
src/main/java/zinc/tdxs/
├── TraditionXiushui.java              # 主入口：注册方块、物品、配方类型
├── TraditionXiushuiClient.java        # 客户端：渲染层（含石磨 cutout 透明）
├── TraditionXiushuiDataGenerator.java # 数据生成入口
├── block/
│   ├── ModBlocks.java                 # 方块与方块物品注册
│   ├── BBlock/                        # 自定义方块：作物、石磨、铁锅、蒸笼、茶杯、豆腐机
│   └── entity/                        # 方块实体：石磨、豆腐机
├── item/                              # 物品注册、食物属性、材料、茶杯物品
├── recipe/                            # 自定义配方（水瓶泡茶等）
├── screen/                            # 豆腐机 GUI 与 ScreenHandler
├── integration/jei/                   # JEI 插件与配方分类
└── datagen/                           # 配方 / 模型 / 语言 / 战利品表 / 标签生成器
```

资源文件位于 `src/main/resources/assets/tradition-xiushui/` 与 `src/main/resources/data/tradition-xiushui/`。

---

## 常见问题

**装进游戏后方块/物品名显示为 `item.tradition-xiushui.xxx`**
语言文件没有生成或没有打包，跑一次 `./gradlew runDatagen` 再 `build`。

**石磨看起来是实心方块，该透明的地方是黑的**
石磨模型依赖 `RenderLayer.getCutout()`。确认 `TraditionXiushuiClient` 中 `ModBlocks.STONE_MILL` 仍在 cutout 列表里，且方块注册时保留了 `.nonOpaque()`。

**JEI 里看不到豆腐机配方**
JEI 是可选依赖（`modCompileOnlyApi`），未安装时模组正常工作但不会显示配方页。

---

## 致谢

- 模板来自 [Fabric Example Mod](https://github.com/FabricMC/fabric-example-mod)
- 模型由 Blockbench 制作

## 许可证

本项目以 **CC0-1.0** 发布，可自由使用、修改与分发。详见 [LICENSE](LICENSE)。
