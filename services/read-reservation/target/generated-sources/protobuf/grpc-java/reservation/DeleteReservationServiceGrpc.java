package reservation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: delete_reservation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DeleteReservationServiceGrpc {

  private DeleteReservationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "reservation.DeleteReservationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<reservation.DeleteReservation.DeleteReservationRequest,
      reservation.DeleteReservation.DeleteReservationResponse> getDeleteReservationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteReservation",
      requestType = reservation.DeleteReservation.DeleteReservationRequest.class,
      responseType = reservation.DeleteReservation.DeleteReservationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.DeleteReservation.DeleteReservationRequest,
      reservation.DeleteReservation.DeleteReservationResponse> getDeleteReservationMethod() {
    io.grpc.MethodDescriptor<reservation.DeleteReservation.DeleteReservationRequest, reservation.DeleteReservation.DeleteReservationResponse> getDeleteReservationMethod;
    if ((getDeleteReservationMethod = DeleteReservationServiceGrpc.getDeleteReservationMethod) == null) {
      synchronized (DeleteReservationServiceGrpc.class) {
        if ((getDeleteReservationMethod = DeleteReservationServiceGrpc.getDeleteReservationMethod) == null) {
          DeleteReservationServiceGrpc.getDeleteReservationMethod = getDeleteReservationMethod =
              io.grpc.MethodDescriptor.<reservation.DeleteReservation.DeleteReservationRequest, reservation.DeleteReservation.DeleteReservationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteReservation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.DeleteReservation.DeleteReservationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.DeleteReservation.DeleteReservationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeleteReservationServiceMethodDescriptorSupplier("DeleteReservation"))
              .build();
        }
      }
    }
    return getDeleteReservationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<reservation.DeleteReservation.RegisterReservationRequest,
      reservation.DeleteReservation.RegisterReservationResponse> getRegisterReservationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RegisterReservation",
      requestType = reservation.DeleteReservation.RegisterReservationRequest.class,
      responseType = reservation.DeleteReservation.RegisterReservationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.DeleteReservation.RegisterReservationRequest,
      reservation.DeleteReservation.RegisterReservationResponse> getRegisterReservationMethod() {
    io.grpc.MethodDescriptor<reservation.DeleteReservation.RegisterReservationRequest, reservation.DeleteReservation.RegisterReservationResponse> getRegisterReservationMethod;
    if ((getRegisterReservationMethod = DeleteReservationServiceGrpc.getRegisterReservationMethod) == null) {
      synchronized (DeleteReservationServiceGrpc.class) {
        if ((getRegisterReservationMethod = DeleteReservationServiceGrpc.getRegisterReservationMethod) == null) {
          DeleteReservationServiceGrpc.getRegisterReservationMethod = getRegisterReservationMethod =
              io.grpc.MethodDescriptor.<reservation.DeleteReservation.RegisterReservationRequest, reservation.DeleteReservation.RegisterReservationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RegisterReservation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.DeleteReservation.RegisterReservationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.DeleteReservation.RegisterReservationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeleteReservationServiceMethodDescriptorSupplier("RegisterReservation"))
              .build();
        }
      }
    }
    return getRegisterReservationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DeleteReservationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeleteReservationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeleteReservationServiceStub>() {
        @java.lang.Override
        public DeleteReservationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeleteReservationServiceStub(channel, callOptions);
        }
      };
    return DeleteReservationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DeleteReservationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeleteReservationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeleteReservationServiceBlockingStub>() {
        @java.lang.Override
        public DeleteReservationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeleteReservationServiceBlockingStub(channel, callOptions);
        }
      };
    return DeleteReservationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DeleteReservationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeleteReservationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeleteReservationServiceFutureStub>() {
        @java.lang.Override
        public DeleteReservationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeleteReservationServiceFutureStub(channel, callOptions);
        }
      };
    return DeleteReservationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void deleteReservation(reservation.DeleteReservation.DeleteReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.DeleteReservation.DeleteReservationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteReservationMethod(), responseObserver);
    }

    /**
     */
    default void registerReservation(reservation.DeleteReservation.RegisterReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.DeleteReservation.RegisterReservationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRegisterReservationMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service DeleteReservationService.
   */
  public static abstract class DeleteReservationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return DeleteReservationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service DeleteReservationService.
   */
  public static final class DeleteReservationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<DeleteReservationServiceStub> {
    private DeleteReservationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeleteReservationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeleteReservationServiceStub(channel, callOptions);
    }

    /**
     */
    public void deleteReservation(reservation.DeleteReservation.DeleteReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.DeleteReservation.DeleteReservationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteReservationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void registerReservation(reservation.DeleteReservation.RegisterReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.DeleteReservation.RegisterReservationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRegisterReservationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service DeleteReservationService.
   */
  public static final class DeleteReservationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<DeleteReservationServiceBlockingStub> {
    private DeleteReservationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeleteReservationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeleteReservationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public reservation.DeleteReservation.DeleteReservationResponse deleteReservation(reservation.DeleteReservation.DeleteReservationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteReservationMethod(), getCallOptions(), request);
    }

    /**
     */
    public reservation.DeleteReservation.RegisterReservationResponse registerReservation(reservation.DeleteReservation.RegisterReservationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRegisterReservationMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service DeleteReservationService.
   */
  public static final class DeleteReservationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<DeleteReservationServiceFutureStub> {
    private DeleteReservationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeleteReservationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeleteReservationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.DeleteReservation.DeleteReservationResponse> deleteReservation(
        reservation.DeleteReservation.DeleteReservationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteReservationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.DeleteReservation.RegisterReservationResponse> registerReservation(
        reservation.DeleteReservation.RegisterReservationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRegisterReservationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DELETE_RESERVATION = 0;
  private static final int METHODID_REGISTER_RESERVATION = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DELETE_RESERVATION:
          serviceImpl.deleteReservation((reservation.DeleteReservation.DeleteReservationRequest) request,
              (io.grpc.stub.StreamObserver<reservation.DeleteReservation.DeleteReservationResponse>) responseObserver);
          break;
        case METHODID_REGISTER_RESERVATION:
          serviceImpl.registerReservation((reservation.DeleteReservation.RegisterReservationRequest) request,
              (io.grpc.stub.StreamObserver<reservation.DeleteReservation.RegisterReservationResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getDeleteReservationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.DeleteReservation.DeleteReservationRequest,
              reservation.DeleteReservation.DeleteReservationResponse>(
                service, METHODID_DELETE_RESERVATION)))
        .addMethod(
          getRegisterReservationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.DeleteReservation.RegisterReservationRequest,
              reservation.DeleteReservation.RegisterReservationResponse>(
                service, METHODID_REGISTER_RESERVATION)))
        .build();
  }

  private static abstract class DeleteReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DeleteReservationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return reservation.DeleteReservation.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DeleteReservationService");
    }
  }

  private static final class DeleteReservationServiceFileDescriptorSupplier
      extends DeleteReservationServiceBaseDescriptorSupplier {
    DeleteReservationServiceFileDescriptorSupplier() {}
  }

  private static final class DeleteReservationServiceMethodDescriptorSupplier
      extends DeleteReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    DeleteReservationServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (DeleteReservationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DeleteReservationServiceFileDescriptorSupplier())
              .addMethod(getDeleteReservationMethod())
              .addMethod(getRegisterReservationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
