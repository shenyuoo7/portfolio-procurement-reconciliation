# 工程物资采购收货与发票对账系统

面向采购应付核算，将采购单、分批收货凭证和发票按采购行关联，检查开票数量是否超过可结算数量。财务可按差异行回查订购、合格实收和开票三项原始数量。

## 核对分批收货与发票数量

运行环境为 JDK 17。

```sh
java portfolio/ReceiptMatch.java
```

本地样例订购 10 件，合格 7 件、拒收 1 件，同一收货凭证录入两次。开票 8 件时返回该行三方数量，改为 7 件时差异表为空。

## 实现与文档

- [查看核心源码 · ReceiptMatch.java](portfolio/ReceiptMatch.java)
- [Apache OFBiz 业务实现](applications/order/src/main/java/org/apache/ofbiz/order/order/OrderServices.java)
- [接口、输入格式与示例](portfolio/README.md)

## 开源组件与许可

Apache OFBiz 提供采购、收货与应付业务。 [Apache OFBiz 固定版本](https://github.com/apache/ofbiz-framework/tree/1a119a757e61598e16471514d9b66196ba1066f6) · [构建文档](README.upstream.md) · [许可说明](LICENSE) · [NOTICE](NOTICE)
