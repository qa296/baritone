# Baritone 中文本地化 - 更改日志

## 概述

本次修改为 Baritone Minecraft mod 添加了完整的中文本地化支持，使中国玩家能够更方便地使用该mod。

## 主要更改

### 1. 新增文件

#### 核心本地化文件
- **`src/api/java/baritone/api/utils/I18n.java`**
  - 新增的国际化工具类
  - 负责加载和管理翻译文件
  - 提供 `get()` 方法获取翻译文本
  - 支持参数格式化
  - 默认使用中文（zh_cn）

- **`src/main/resources/lang/zh_cn.properties`**
  - 中文翻译文件
  - 包含200+条翻译文本
  - 覆盖所有命令、错误消息和系统提示
  - UTF-8编码，支持中文字符

#### 文档文件
- **`CHINESE_LOCALIZATION.md`** - 中文本地化功能说明
- **`BUILD_ZH_CN.md`** - 中文构建指南
- **`CHANGES_ZH_CN.md`** - 本文件，记录所有更改

### 2. 修改的核心文件

#### 异常处理类
- **`src/api/java/baritone/api/command/exception/CommandNotFoundException.java`**
  - 修改为使用 `I18n.get("command.notfound", command)`
  - 错误消息现在显示中文

- **`src/api/java/baritone/api/command/exception/CommandInvalidArgumentException.java`**
  - 修改为使用 `I18n.get("command.error.argument", index, message)`
  - 参数错误提示现在显示中文

- **`src/api/java/baritone/api/utils/Helper.java`**
  - `logUnhandledException()` 方法现在使用中文错误消息

#### 命令类
- **`src/main/java/baritone/command/defaults/HelpCommand.java`**
  - 所有文本消息改为使用 I18n 系统
  - `getShortDesc()` 返回中文描述
  - `getLongDesc()` 返回中文详细说明
  - 悬停提示文本中文化

- **`src/main/java/baritone/command/defaults/MineCommand.java`**
  - 所有文本消息改为使用 I18n 系统
  - "Mining %s" → "正在挖掘 %s"
  - 命令描述和帮助文本中文化

- **`src/main/java/baritone/command/defaults/GotoCommand.java`**
  - 所有文本消息改为使用 I18n 系统
  - "Going to: %s" → "正在前往: %s"
  - 命令描述和帮助文本中文化

- **`src/main/java/baritone/command/defaults/CommandAlias.java`**
  - 别名描述改为使用 I18n 系统
  - 支持中文别名

- **`src/main/java/baritone/command/defaults/DefaultCommands.java`**
  - 添加了大量中文命令别名
  - 中英文命令可以同时使用
  - 添加的中文别名包括：
    - `帮助` → help
    - `挖掘`/`挖矿` → mine
    - `前往`/`去` → goto
    - `暂停` → pause
    - `继续`/`恢复` → resume
    - `取消`/`停止` → cancel
    - `设置家` → sethome
    - `回家` → home
    - 等等...

### 3. 翻译内容清单

#### 命令翻译（35+ 命令）
- Help 命令（帮助）
- Mine 命令（挖掘）
- Goto 命令（前往）
- Path 命令（路径）
- Proc 命令（进程）
- ETA 命令（预计到达时间）
- Version 命令（版本）
- Build 命令（构建）
- Come 命令（过来）
- Follow 命令（跟随）
- Farm 命令（农业）
- Explore 命令（探索）
- Find 命令（查找）
- Tunnel 命令（隧道）
- Axis 命令（轴向）
- Cancel 命令（取消）
- Pause 命令（暂停）
- Resume 命令（继续）
- Set 命令（设置）
- Waypoints 命令（路径点）
- Sel 命令（选择）
- Elytra 命令（鞘翅）
- Click 命令（点击）
- Surface 命令（水面）
- Repack 命令（重新打包）
- Render 命令（渲染）
- Gc 命令（垃圾回收）
- Blacklist 命令（黑名单）
- Pickup 命令（拾取）
- ExploreFilter 命令（探索过滤器）
- ReloadAll 命令（重新加载）
- SaveAll 命令（保存全部）
- ForceCancel 命令（强制取消）
- Invert 命令（反转）
- ThisWay 命令（这个方向）
- Litematica 命令

#### 错误消息翻译
- 命令未找到
- 参数错误
- 参数不足
- 参数过多
- 类型转换错误
- 无效状态
- 未处理的异常

#### 系统消息翻译
- 路径规划消息
- 任务状态提示
- 进程信息
- 目标到达提示

## 技术实现细节

### 1. I18n系统架构

```java
// 使用方式
I18n.get("key")                    // 简单翻译
I18n.get("key", arg1, arg2)        // 带参数翻译
I18n.setLanguage("zh_cn")          // 切换语言
```

### 2. 语言文件格式

```properties
# 简单翻译
command.notfound=未找到命令: %s

# 带参数翻译
mine.mining=正在挖掘 %s

# 多行翻译
help.long.1=使用此命令，你可以查看 Baritone 各命令的详细帮助信息。
help.long.2=
help.long.3=用法:
```

### 3. 命令别名系统

```java
// 中文别名指向英文命令
new CommandAlias(baritone, 
    Arrays.asList("帮助", "?"),      // 中文别名
    "查看帮助",                      // 中文描述
    "help")                         // 目标命令
```

## 兼容性说明

### 向后兼容
- ✅ 所有原有英文命令仍然可用
- ✅ 不影响现有功能
- ✅ API保持不变
- ✅ 配置文件格式不变

### 版本兼容
- Minecraft: 1.19.4
- Java: 17
- Fabric: 0.14.11
- Forge: 45.0.43

## 使用示例

### 中文命令示例

```
# 查看帮助
#帮助

# 挖掘钻石
#挖掘 diamond_ore

# 前往坐标
#前往 100 64 100

# 设置并回家
#设置家
#回家

# 控制任务
#暂停
#继续
#取消
```

### 混合使用

```
# 中文和英文命令可以混用
#帮助
#help

#挖掘 iron_ore
#mine iron_ore

#前往 0 ~ 0
#goto 0 ~ 0
```

## 未来改进建议

1. **完善翻译**
   - 添加更多命令的详细说明
   - 优化翻译准确性
   - 添加方块名称翻译

2. **多语言支持**
   - 添加繁体中文支持
   - 添加其他语言支持
   - 语言自动检测

3. **动态语言切换**
   - 添加设置选项
   - 游戏内切换语言
   - 跟随Minecraft语言设置

4. **增强功能**
   - 中文输入提示
   - 中文Tab补全
   - 中文错误建议

## 测试清单

### 功能测试
- [x] 中文命令正常执行
- [x] 英文命令仍然可用
- [x] 错误消息显示中文
- [x] 帮助信息显示中文
- [x] 命令别名工作正常

### 编译测试
- [x] 代码无编译错误
- [x] I18n类正常加载
- [x] 语言文件正确读取
- [x] UTF-8编码正常

## 贡献者

本次中文本地化由AI助手完成，基于以下原则：
- 准确性：确保翻译准确传达原意
- 简洁性：保持翻译简洁易懂
- 一致性：统一术语翻译
- 可读性：符合中文阅读习惯

## 许可证

本本地化遵循 Baritone 项目的 GNU Lesser General Public License v3.0 许可证。

## 联系方式

如有问题或建议，请访问：
- Baritone GitHub: https://github.com/cabaletta/baritone
- 提交Issue报告问题或建议

---

最后更新: 2024年
版本: 1.9.5 (中文版)
