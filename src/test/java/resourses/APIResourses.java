package resourses;

public enum APIResourses {

	
	registerAPI("/api/v1/auth/register"),
	loginAPI("/api/v1/auth/login"),
	getAllPostsAPI("/api/posts"),
	createCategoryAPI("/api/category"),
	createBlogAPI("/api/user/{userId}/category/{categoryId}/posts"),
	getSinglePostAPI("/api/posts/{postId}"),
	updatePostAPI("/api/posts/{postId}"),
	deletePostAPI("/api/posts/{postId}"),
	searchPostAPI("/api/posts/search/{keyword}"),
	selectCategoryPostAPI("/api/post_category"),
	uploadImageAPI("/api/post/image/upload/{postId}");
	private String resource;

APIResourses(String resource) 
{
	this.resource=resource;
}
	
	
public String getResource()
{
	
	return resource;
	
}
	
		
	
	
	
	
	
	
	
	
	
	
	
}
