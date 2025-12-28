# Baritone 中文版构建指南

本文档说明如何构建带有中文本地化的 Baritone mod。

## 前置要求

- Java 17 或更高版本
- Gradle（已包含在项目中的gradlew）

## 构建步骤

### 1. 检查Java版本

```bash
java -version
```

确保安装了Java 17或更高版本。

### 2. 构建项目

在项目根目录执行：

```bash
# Linux/Mac
./gradlew build

# Windows
gradlew.bat build
```

### 3. 查找生成的文件

构建完成后，可以在以下位置找到生成的jar文件：

**Fabric版本（推荐）：**
```
fabric/build/libs/baritone-fabric-[version].jar
```

**Forge版本：**
```
forge/build/libs/baritone-forge-[version].jar
```

**Tweaker版本（用于旧版启动器）：**
```
tweaker/build/libs/baritone-tweaker-[version].jar
```

### 4. 安装mod

将生成的jar文件复制到Minecraft的mods文件夹：

- **Windows**: `%APPDATA%\.minecraft\mods\`
- **Linux**: `~/.minecraft/mods/`
- **Mac**: `~/Library/Application Support/minecraft/mods/`

## 使用说明

### 中文命令示例

安装后，你可以在游戏中使用以下中文命令：

```
#帮助          - 查看所有命令
#挖掘 diamond_ore - 挖掘钻石矿
#前往 100 64 100  - 前往指定坐标
#设置家         - 设置家路径点
#回家          - 返回家路径点
#浮出          - 浮出水面
#取消          - 取消当前任务
```

同时也支持原来的英文命令：
```
#help
#mine diamond_ore
#goto 100 64 100
#sethome
#home
#surface
#cancel
```

### 命令前缀

默认命令前缀是 `#`，也可以使用：
- `#`
- `.`
- `~`

可以在设置中修改命令前缀。

## 中文化内容

本版本已中文化的内容包括：

### 命令
- ✅ 所有命令的短描述
- ✅ 所有命令的长描述和用法说明
- ✅ 命令别名（支持中文命令名）

### 错误消息
- ✅ 命令未找到错误
- ✅ 参数错误
- ✅ 参数数量错误
- ✅ 类型转换错误

### 系统消息
- ✅ 路径规划消息
- ✅ 任务状态提示
- ✅ 进程信息

## 故障排除

### 构建失败

如果构建失败，请尝试：

1. 清理构建缓存：
```bash
./gradlew clean
```

2. 重新构建：
```bash
./gradlew build --no-daemon
```

### 找不到Java

如果提示找不到Java，请：

1. 安装Java 17：
   - Windows: 从 [Adoptium](https://adoptium.net/) 下载安装
   - Linux: `sudo apt install openjdk-17-jdk`
   - Mac: `brew install openjdk@17`

2. 设置JAVA_HOME环境变量

### 游戏中看不到中文

1. 确认Minecraft语言设置为简体中文
2. 确认使用的是最新构建的jar文件
3. 检查游戏日志是否有错误信息

## 版本信息

- **Minecraft版本**: 1.19.4
- **Baritone版本**: 1.9.5
- **支持的加载器**: Fabric, Forge, Tweaker

## 技术细节

### 本地化系统架构

1. **I18n类** (`src/api/java/baritone/api/utils/I18n.java`)
   - 负责加载properties文件
   - 提供翻译文本获取接口
   - 支持格式化参数

2. **语言文件** (`src/main/resources/lang/zh_cn.properties`)
   - UTF-8编码
   - 键值对格式
   - 支持参数占位符(%s)

3. **命令别名**
   - 在DefaultCommands中注册中文别名
   - 映射到原有英文命令
   - 保持向后兼容

### 添加新翻译

要添加新的翻译文本：

1. 在 `zh_cn.properties` 文件中添加键值对：
```properties
your.key=你的翻译文本
```

2. 在代码中使用：
```java
I18n.get("your.key")
```

3. 支持参数：
```properties
your.key=你的翻译 %s
```
```java
I18n.get("your.key", "参数值")
```

## 相关链接

- [Baritone官方文档](https://github.com/cabaletta/baritone)
- [Baritone使用指南](USAGE.md)
- [Baritone功能列表](FEATURES.md)

## 许可证

本项目遵循 GNU Lesser General Public License v3.0。详见 LICENSE 文件。
