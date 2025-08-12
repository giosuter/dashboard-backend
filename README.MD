LOCALHOST
---------

<div>
	<ul>	
		<li> http://localhost:8080/dashboard-backend/api/info</li>
		<li>http://localhost:8080/dashboard-backend/api/time</li>
		<li>http://localhost:8080/dashboard-backend/api/news</li>
		<li>http://localhost:8080/dashboard-backend/api/stats</li>
		<li>http://localhost:8080/dashboard-backend/actuator/mappings</li>
	</ul>
</div>


************************************************************************************


PRODUCTION
----------

<div>
	<ul>	
		<li>https://devprojects.ch/dashboard</li>
		<li>http://devprojects.ch/dashboard-backend/api/info</li>
		<li>http://devprojects.ch/dashboard-backend/api/time</li>
		<li>http://devprojects.ch/dashboard-backend/api/news</li>
		<li>http://devprojects.ch/dashboard-backend/api/stats</li>
		<li>http://devprojects.ch/dashboard-backend/actuator/mappings</li>
	</ul>
</div>


Switch to home directory (/Users/giovannisuter)

To build & deploy Dashboard Front-End: ./build_copy_dashboard_backend.sh
             
Build & Deploy Dashboard Back-End: ./build_copy_dashboard_backend.sh

<br><br><br>
<br><br><br>
[Dashboard Front-End](https://devprojects.ch/dashboard)

[Dashboard Front-End](https://devprojects.ch/dashboard)

************************************************************************************

Deployment script for Front-End
-------------------------------

<b>Change directory to:</b><br>
cd ~/dev/projects/dashboard/front-end/dashboard-frontend <br><br>

<b>Then run and build Angular production configuration:</b><br>
ng build --configuration production --base-href /dashboard/