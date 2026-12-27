package ds;

import java.util.ArrayDeque;
import java.util.Queue;

public class BinarySearchTree {
	TreeNode root;
	int count=0;
	boolean flag;
	public boolean add(int key)
	{
		flag=true;
		root=add(root,key);
		return flag;
	}
	public TreeNode add(TreeNode n,int key)
	{
		if(n==null)
		{
		TreeNode a=new TreeNode(key);
		count++;
		return a;
	}
	   if(key<n.key)
		   n.left=add(n.left,key);
	   else if(key>n.key)
		   n.right=add(n.right,key);
	   else
		   flag=false;
	   return n;
	}
	public int size()
	{
		return count;
	}
	public void levelorder()
	{
		Queue<TreeNode>q=new ArrayDeque<TreeNode>();
		if(root==null)
			return;
		q.add(root);
		while(!q.isEmpty())
		{
			TreeNode n=q.poll();
			System.out.println(n.key);
			if(n.left!=null)
				q.add(n.left);
			if(n.right!=null)
				q.add(n.right);
		}
	}
	public void pre_order()
	{
		pre_order(root);
	}
	public void in_order()
	{
		in_order(root);
	}
	public void post_order()
	{
		post_order(root);
	}
	public void remove(int key)
	{
		root=remove(root,key);
	}
	public TreeNode remove(TreeNode n,int key)
	{
		if(n==null)
			return null;
		if(key<n.key)
			n.left=remove(n.left,key);
		else if(key>n.key)
			n.right=remove(n.right,key);
		else
		{
			if(n.right==null)
			{
				count--;
				return n.left;
			}
			else if(n.left==null)
			{
				count--;
				return n.right;
			}
			else
			{
				n.key=min(n.right);
				n.right=remove(n.right,n.key);
			}
			
		}
		return n;
	}
	public int min(TreeNode n)
	{
		int key=n.key;
		while(n.left!=null)
		{
			key=n.left.key;
			n=n.left;
		}
		return key;
	}
	
	public void pre_order(TreeNode n)
	{
		if(n==null)
			return;
		System.out.println(n.key+" ");
		pre_order(n.left);
		pre_order(n.right);
	}
	public void in_order(TreeNode n)
	{
		if(n==null)
			return;
		in_order(n.left);
		System.out.println(n.key+" ");
		in_order(n.right);
	}
	public void post_order(TreeNode n)
	{
		if(n==null)
			return;
		post_order(n.left);
		post_order(n.right);
		System.out.println(n.key+" ");
	}
	public boolean contains(int ele)
	{
		TreeNode curr=root;
		while(curr!=null) 
		{
			if(curr.key==ele)
				return true;
			else if(ele<curr.key)curr=curr.left;
			else
				curr=curr.right;
		}
		return false;
	}


}
	


