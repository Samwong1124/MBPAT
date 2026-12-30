-- MBPAT 0.1 · Safe test logger for GameGuardian
-- This script records manual observations only.
-- It does not scan, read, or write Minecraft process memory.

gg.alert("MBPAT 0.1\n只讀測試紀錄模式\n不會修改 Minecraft 記憶體或伺服器資料。")

local function stamp()
  return os.date("%Y-%m-%d %H:%M:%S")
end

local function save(line)
  local path = "/sdcard/MBPAT"
  os.execute('mkdir -p "' .. path .. '"')
  local f = io.open(path .. "/test-log.txt", "a")
  if f then
    f:write(stamp() .. "  " .. line .. "\n")
    f:close()
    gg.toast("已儲存測試紀錄")
  else
    gg.alert("無法寫入 /sdcard/MBPAT/test-log.txt")
  end
end

while true do
  local choice = gg.choice({
    "記錄生命值觀察",
    "記錄移動／跳躍觀察",
    "記錄座標／位置觀察",
    "輸入自訂備註",
    "停止腳本"
  }, nil, "MBPAT · 測試紀錄")
  if choice == nil or choice == 5 then
    gg.toast("MBPAT 已停止")
    break
  elseif choice == 1 then
    save("觀察：生命值")
  elseif choice == 2 then
    save("觀察：移動／跳躍")
  elseif choice == 3 then
    save("觀察：座標／位置")
  elseif choice == 4 then
    local r = gg.prompt({"測試備註"}, {""}, {"text"})
    if r and r[1] and r[1] ~= "" then save("備註：" .. r[1]) end
  end
end
