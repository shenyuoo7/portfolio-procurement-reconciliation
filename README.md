# 工程物资采购收货与发票对账系统

面向采购应付核算，将采购单、分批收货凭证和发票按采购行关联，检查开票数量是否超过可结算数量。财务可按差异行回查订购、合格实收和开票三项原始数量。

**[查看核心源码 · `ReceiptMatch.java`](portfolio/ReceiptMatch.java)**

## 快速运行

在本仓库根目录运行。环境要求：JDK 17。

```sh
java portfolio/ReceiptMatch.java
```

## 验证范围

本地样例订购 10 件，合格 7 件、拒收 1 件，同一收货凭证录入两次。开票 8 件时返回该行三方数量，改为 7 件时差异表为空。

[输入格式、接口说明与更多用法](portfolio/README.md)

## 接口与来源

本仓库包含 ofbiz-framework 工程快照，本页介绍的实现位于 `portfolio/`。[原工程说明](README.upstream.md) · [来源与对应版本](portfolio/UPSTREAM.md)
