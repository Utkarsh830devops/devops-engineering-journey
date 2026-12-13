servers = ["APP-01", "APP-02", "DB-01", "WEB-01", "API-01"]
cpu_usage = [45, 92, 78, 60, 98]
for i in range(len(servers)):
    print("Server Name :", servers[i])
    print("CPU_Usage :", cpu_usage[i])
    if cpu_usage[i] >= 90:
        if cpu_usage[i] >= 95:
           print("Immediate Escalation Required") 
        print("Critical Alert")
    elif cpu_usage[i] >= 75:
        print("Warning Alert")
    else:
        print("Normal")   
    print("--------------------")          