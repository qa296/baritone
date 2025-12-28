# Baritone 中文本地化

本项目已添加中文本地化支持，使Baritone mod的命令、错误消息等文本内容支持中文显示。

## 功能特性

- ✅ 完整的中文翻译系统
- ✅ 所有命令的中文描述和帮助信息
- ✅ 错误消息的中文提示
- ✅ 支持动态语言切换（默认使用中文）

## 本地化文件位置

主要的本地化文件位于：
- `src/main/resources/lang/zh_cn.properties` - 中文翻译文件

## 已本地化的内容

### 命令系统
- Help 命令（帮助）
- Mine 命令（挖掘）
- Goto 命令（前往）
- 以及其他所有Baritone命令的基础本地化

### 错误消息
- 命令未找到错误
- 参数错误提示
- 参数数量错误
- 类型转换错误
- 等等

### 系统消息
- 路径规划消息
- 任务状态提示
- 进程信息
- 等等

## 使用方法

### 1. 编译项目

```bash
./gradlew build
```

构建完成后，在以下目录可以找到生成的 .jar 文件：
- Fabric版本: `fabric/build/libs/baritone-fabric-*.jar`
- Forge版本: `forge/build/libs/baritone-forge-*.jar`

### 2. 安装Mod

将生成的 .jar 文件复制到你的 Minecraft mods 文件夹中。

### 3. 切换语言（可选）

如果需要切换回英文或其他语言，可以通过代码调用：

```java
baritone.api.utils.I18n.setLanguage("en_us");  // 切换到英文
baritone.api.utils.I18n.setLanguage("zh_cn");  // 切换到中文
```

## 技术实现

本地化系统通过以下方式实现：

1. **I18n类** (`src/api/java/baritone/api/utils/I18n.java`)
   - 负责加载和管理翻译文件
   - 提供翻译文本的获取接口
   - 支持参数格式化

2. **语言文件** (`src/main/resources/lang/zh_cn.properties`)
   - 包含所有中文翻译文本
   - 使用键值对格式
   - 支持UTF-8编码

3. **修改的命令类**
   - 所有命令类已更新为使用 `I18n.get()` 方法
   - 错误异常类已更新为使用翻译系统

## 扩展本地化

如果需要添加更多翻译，请按以下步骤操作：

1. 在 `zh_cn.properties` 文件中添加新的翻译键值对
2. 在相应的Java代码中使用 `I18n.get("your.key")` 调用
3. 如需支持其他语言，创建对应的语言文件（如 `en_us.properties`）

## 示例

```properties
# zh_cn.properties
mine.mining=正在挖掘 %s
```

```java
// 在Java代码中使用
logDirect(I18n.get("mine.mining", boms.toString()));
```

## 兼容性

- Minecraft 版本: 1.19.4
- Java 版本: 17
- 支持 Fabric 和 Forge 加载器

## 贡献

欢迎提交翻译改进和新的本地化文件！

## 许可证

本本地化功能遵循 Baritone 项目的原始许可证 (LGPL-3.0)。
