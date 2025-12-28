/*
 * This file is part of Baritone.
 *
 * Baritone is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Baritone is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Baritone.  If not, see <https://www.gnu.org/licenses/>.
 */

package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.ICommand;

import java.util.*;

public final class DefaultCommands {

    private DefaultCommands() {
    }

    public static List<ICommand> createAll(IBaritone baritone) {
        Objects.requireNonNull(baritone);
        List<ICommand> commands = new ArrayList<>(Arrays.asList(
                new HelpCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("帮助", "?"), "查看帮助", "help"),
                new SetCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("设置", "设定"), "查看或修改设置", "set"),
                new CommandAlias(baritone, Arrays.asList("修改项", "已修改"), "列出已修改的设置", "set modified"),
                new CommandAlias(baritone, Arrays.asList("重置", "复位"), "重置所有设置或某一项", "set reset"),
                new CommandAlias(baritone, Arrays.asList("modified", "mod", "baritone", "modifiedsettings"), "List modified settings", "set modified"),
                new CommandAlias(baritone, "reset", "Reset all settings or just one", "set reset"),
                new GoalCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("目标"), "设置目标", "goal"),
                new GotoCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("前往", "去"), "前往坐标或方块", "goto"),
                new PathCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("路径"), "管理路径", "path"),
                new ProcCommand(baritone),
                new ETACommand(baritone),
                new VersionCommand(baritone),
                new RepackCommand(baritone),
                new BuildCommand(baritone),
                //new SchematicaCommand(baritone),
                new LitematicaCommand(baritone),
                new ComeCommand(baritone),
                new AxisCommand(baritone),
                new ForceCancelCommand(baritone),
                new GcCommand(baritone),
                new InvertCommand(baritone),
                new TunnelCommand(baritone),
                new RenderCommand(baritone),
                new FarmCommand(baritone),
                new FollowCommand(baritone),
                new PickupCommand(baritone),
                new ExploreFilterCommand(baritone),
                new ReloadAllCommand(baritone),
                new SaveAllCommand(baritone),
                new ExploreCommand(baritone),
                new BlacklistCommand(baritone),
                new FindCommand(baritone),
                new MineCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("挖掘", "挖矿"), "挖掘方块", "mine"),
                new ClickCommand(baritone),
                new SurfaceCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("浮出", "水面"), "浮出水面", "surface"),
                new ThisWayCommand(baritone),
                new WaypointsCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("路径点", "航点"), "管理路径点", "waypoints"),
                new CommandAlias(baritone, Arrays.asList("设置家", "sethome"), "设置家路径点", "waypoints save home"),
                new CommandAlias(baritone, Arrays.asList("回家", "home"), "回到家路径点", "waypoints goto home"),
                new CommandAlias(baritone, "sethome", "Sets your home waypoint", "waypoints save home"),
                new CommandAlias(baritone, "home", "Path to your home waypoint", "waypoints goto home"),
                new SelCommand(baritone),
                new ElytraCommand(baritone),
                new CommandAlias(baritone, Arrays.asList("鞘翅", "飞行"), "鞘翅飞行", "elytra")
        ));
        ExecutionControlCommands prc = new ExecutionControlCommands(baritone);
        commands.add(prc.pauseCommand);
        commands.add(new CommandAlias(baritone, Arrays.asList("暂停"), "暂停 Baritone", "pause"));
        commands.add(prc.resumeCommand);
        commands.add(new CommandAlias(baritone, Arrays.asList("继续", "恢复"), "恢复 Baritone", "resume"));
        commands.add(prc.pausedCommand);
        commands.add(new CommandAlias(baritone, Arrays.asList("是否暂停", "暂停状态"), "查看是否暂停", "paused"));
        commands.add(prc.cancelCommand);
        commands.add(new CommandAlias(baritone, Arrays.asList("取消", "停止"), "取消当前任务", "cancel"));
        return Collections.unmodifiableList(commands);
    }
}
