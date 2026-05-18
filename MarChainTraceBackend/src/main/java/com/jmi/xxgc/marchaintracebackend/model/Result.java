package com.jmi.xxgc.marchaintracebackend.model;


import lombok.Data;

@Data
public class Result<T> {

	private int code;
	private String message;
	private T data;
	private boolean success;
	
	/**
	 *  成功时候的调用
	 * */
	public static <T> Result<T> success(T data,String message){
		Result<T> result = new Result<T>();
		result.code = 200;
		result.success = true;
		result.message = message;
		result.data = data;
		return result;
	}
	public static <T> Result<T> fail(T data,String message){
		Result<T> result = new Result<T>();
		result.code = 400;
		result.success = true;
		result.message = message;
		result.data = data;
		return result;
	}
	
	/**
	 *  失败时候的调用
	 * */
//	public static <T> Result<T> error(ResultVO resultVO){
//		return new Result<T>(resultVO);
//	}
//
//	private Result(T data) {
//		this.data = data;
//	}
//
//	private Result(int code, String msg) {
//		this.code = code;
//		this.message = msg;
//	}

}
