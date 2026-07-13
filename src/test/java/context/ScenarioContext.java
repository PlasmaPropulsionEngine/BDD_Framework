package context;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {


	 private Map<String, Object> data = new HashMap<String,Object>();

	public Map<String, Object> getData() {
		return data;
	}

	public void setData(Map<String, Object> data) {
		this.data = data;
	}
	
	 public void setContext(String key, Object value) {
	        data.put(key, value);
	    }

	    // Retrieve by key
	    public Object getContext(String key) {
	        return data.get(key);
	    }
	
	
	
	
	
}
