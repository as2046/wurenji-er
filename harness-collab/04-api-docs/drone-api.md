# 无人机管理 API

**模块**：`DroneController`  
**基础路径**：`/api/drones`  
**最后更新**：2026-05-27

---

## GET /api/drones

分页查询无人机列表。

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| keyword | string | 否 | 型号/序列号模糊匹配 |
| pageNum | int | 否 | 页码，默认 1 |
| pageSize | int | 否 | 每页条数，默认 10 |

**响应**：`AjaxResult`，`data` 为 `{ rows, total }`

---

## GET /api/drones/{id}

根据 ID 查询详情。

---

## POST /api/drones

创建无人机。

**请求体**：`DroneCreateRequest`（modelName、serialNumber 必填）

---

## PUT /api/drones/{id}

更新无人机。

---

## DELETE /api/drones/{id}

删除无人机。

---

## GET /api/drones/generate-attributes

生成推荐属性（本地规则引擎，可替换为 AI 服务）。

**响应 data 示例**：

```json
{
  "modelName": "DJI-Mavic-3-4821",
  "serialNumber": "SN-20260527-A1B2C3",
  "manufacturer": "DJI",
  "weightKg": 0.92,
  "maxFlightMinutes": 46,
  "maxRangeKm": 15.0,
  "cameraType": "4K Hasselblad",
  "status": "ACTIVE"
}
```
