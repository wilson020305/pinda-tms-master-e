#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
品达TMS前端本地服务器启动脚本
使用Python内置的HTTP服务器来提供静态文件服务
"""

import http.server
import socketserver
import os
import sys
import webbrowser
import time
from pathlib import Path

def start_server():
    """启动本地HTTP服务器"""
    
    # 获取当前脚本所在目录
    current_dir = Path(__file__).parent.absolute()
    
    # 切换到前端目录
    os.chdir(current_dir)
    
    # 设置端口
    PORT = 8080
    
    # 创建HTTP服务器
    Handler = http.server.SimpleHTTPRequestHandler
    
    try:
        with socketserver.TCPServer(("", PORT), Handler) as httpd:
            print("=" * 60)
            print("🚀 品达TMS前端服务器启动成功！")
            print("=" * 60)
            print(f"📁 服务目录: {current_dir}")
            print(f"🌐 服务地址: http://localhost:{PORT}")
            print(f"📄 主页面: http://localhost:{PORT}/index-cdn.html")
            print("=" * 60)
            print("💡 提示:")
            print("   1. 保持此窗口打开，不要关闭")
            print("   2. 在浏览器中访问上述地址")
            print("   3. 按 Ctrl+C 停止服务器")
            print("=" * 60)
            
            # 自动打开浏览器
            print("🔄 正在打开浏览器...")
            time.sleep(1)
            webbrowser.open(f"http://localhost:{PORT}/index-cdn.html")
            
            print("✅ 服务器运行中，按 Ctrl+C 停止...")
            httpd.serve_forever()
            
    except KeyboardInterrupt:
        print("\n\n🛑 服务器已停止")
        print("感谢使用品达TMS系统！")
    except OSError as e:
        if "Address already in use" in str(e):
            print(f"❌ 端口 {PORT} 已被占用")
            print(f"请尝试使用其他端口或关闭占用该端口的程序")
        else:
            print(f"❌ 启动服务器失败: {e}")
    except Exception as e:
        print(f"❌ 未知错误: {e}")

if __name__ == "__main__":
    start_server()
