# 个人博客与文章归档系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/46543) · [GitHub](https://github.com/ouyangxiaobai/blog-archive-boot) · [Gitee](https://gitee.com/asdfasdasdfe/blog-archive-boot)

博客按标签、分类和归档时间组织文章，包含评论与后台维护。原工程保留 com.lrm 和 com.xlc 两套同名启动类，本地运行时只选择其中一套。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 博客文章列表

![博客文章列表](docs/1.png)

### 管理端登录

![管理端登录](docs/2.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 6 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE blog2 CHARACTER SET utf8mb4;
USE blog2;
SOURCE schema.sql;
~~~

## 部署应用

先在 [开发配置](src/main/resources/application-dev.yml) 修改数据库连接，确认 [主配置](src/main/resources/application.yml) 启用 dev。用 JDK 8 导入 Maven 项目，从 IDE 单独启动 com.lrm.BlogApplication，避免同时启动两套应用。打包时显式指定所选主类。

请勿将本机数据库口令提交到仓库。

## 功能检查

建立测试分类、标签与文章。发布后按分类筛选，再到归档页面按时间查找同一篇文章。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
