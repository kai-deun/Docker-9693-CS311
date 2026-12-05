package reservation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: reservation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CreateReservationServiceGrpc {

  private CreateReservationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "reservation.CreateReservationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<reservation.ReservationOuterClass.CreateReservationRequest,
      reservation.ReservationOuterClass.Reservation> getCreateReservationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateReservation",
      requestType = reservation.ReservationOuterClass.CreateReservationRequest.class,
      responseType = reservation.ReservationOuterClass.Reservation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.ReservationOuterClass.CreateReservationRequest,
      reservation.ReservationOuterClass.Reservation> getCreateReservationMethod() {
    io.grpc.MethodDescriptor<reservation.ReservationOuterClass.CreateReservationRequest, reservation.ReservationOuterClass.Reservation> getCreateReservationMethod;
    if ((getCreateReservationMethod = CreateReservationServiceGrpc.getCreateReservationMethod) == null) {
      synchronized (CreateReservationServiceGrpc.class) {
        if ((getCreateReservationMethod = CreateReservationServiceGrpc.getCreateReservationMethod) == null) {
          CreateReservationServiceGrpc.getCreateReservationMethod = getCreateReservationMethod =
              io.grpc.MethodDescriptor.<reservation.ReservationOuterClass.CreateReservationRequest, reservation.ReservationOuterClass.Reservation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateReservation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.CreateReservationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.Reservation.getDefaultInstance()))
              .setSchemaDescriptor(new CreateReservationServiceMethodDescriptorSupplier("CreateReservation"))
              .build();
        }
      }
    }
    return getCreateReservationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CreateReservationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CreateReservationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CreateReservationServiceStub>() {
        @java.lang.Override
        public CreateReservationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CreateReservationServiceStub(channel, callOptions);
        }
      };
    return CreateReservationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CreateReservationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CreateReservationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CreateReservationServiceBlockingStub>() {
        @java.lang.Override
        public CreateReservationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CreateReservationServiceBlockingStub(channel, callOptions);
        }
      };
    return CreateReservationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CreateReservationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CreateReservationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CreateReservationServiceFutureStub>() {
        @java.lang.Override
        public CreateReservationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CreateReservationServiceFutureStub(channel, callOptions);
        }
      };
    return CreateReservationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void createReservation(reservation.ReservationOuterClass.CreateReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateReservationMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CreateReservationService.
   */
  public static abstract class CreateReservationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CreateReservationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CreateReservationService.
   */
  public static final class CreateReservationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CreateReservationServiceStub> {
    private CreateReservationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CreateReservationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CreateReservationServiceStub(channel, callOptions);
    }

    /**
     */
    public void createReservation(reservation.ReservationOuterClass.CreateReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateReservationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CreateReservationService.
   */
  public static final class CreateReservationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CreateReservationServiceBlockingStub> {
    private CreateReservationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CreateReservationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CreateReservationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public reservation.ReservationOuterClass.Reservation createReservation(reservation.ReservationOuterClass.CreateReservationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateReservationMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CreateReservationService.
   */
  public static final class CreateReservationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CreateReservationServiceFutureStub> {
    private CreateReservationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CreateReservationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CreateReservationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.ReservationOuterClass.Reservation> createReservation(
        reservation.ReservationOuterClass.CreateReservationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateReservationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_RESERVATION = 0;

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
        case METHODID_CREATE_RESERVATION:
          serviceImpl.createReservation((reservation.ReservationOuterClass.CreateReservationRequest) request,
              (io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation>) responseObserver);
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
          getCreateReservationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.ReservationOuterClass.CreateReservationRequest,
              reservation.ReservationOuterClass.Reservation>(
                service, METHODID_CREATE_RESERVATION)))
        .build();
  }

  private static abstract class CreateReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CreateReservationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return reservation.ReservationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CreateReservationService");
    }
  }

  private static final class CreateReservationServiceFileDescriptorSupplier
      extends CreateReservationServiceBaseDescriptorSupplier {
    CreateReservationServiceFileDescriptorSupplier() {}
  }

  private static final class CreateReservationServiceMethodDescriptorSupplier
      extends CreateReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CreateReservationServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (CreateReservationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CreateReservationServiceFileDescriptorSupplier())
              .addMethod(getCreateReservationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
