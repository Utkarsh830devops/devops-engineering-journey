CPU_Usages = 95
if CPU_Usages >= 90:
  if CPU_Usages >=95:
   print("Immediate Escalation Required")
  else: 
   print("Critical Alert")
elif CPU_Usages >= 75:  
  print("Warning Alert")  
else: 
  print("CPU Usages Normal")  