package reservation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: reservation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UpdateReservationServiceGrpc {

  private UpdateReservationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "reservation.UpdateReservationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<reservation.ReservationOuterClass.Reservation,
      reservation.ReservationOuterClass.Reservation> getUpdateReservationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateReservation",
      requestType = reservation.ReservationOuterClass.Reservation.class,
      responseType = reservation.ReservationOuterClass.Reservation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.ReservationOuterClass.Reservation,
      reservation.ReservationOuterClass.Reservation> getUpdateReservationMethod() {
    io.grpc.MethodDescriptor<reservation.ReservationOuterClass.Reservation, reservation.ReservationOuterClass.Reservation> getUpdateReservationMethod;
    if ((getUpdateReservationMethod = UpdateReservationServiceGrpc.getUpdateReservationMethod) == null) {
      synchronized (UpdateReservationServiceGrpc.class) {
        if ((getUpdateReservationMethod = UpdateReservationServiceGrpc.getUpdateReservationMethod) == null) {
          UpdateReservationServiceGrpc.getUpdateReservationMethod = getUpdateReservationMethod =
              io.grpc.MethodDescriptor.<reservation.ReservationOuterClass.Reservation, reservation.ReservationOuterClass.Reservation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateReservation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.Reservation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.Reservation.getDefaultInstance()))
              .setSchemaDescriptor(new UpdateReservationServiceMethodDescriptorSupplier("UpdateReservation"))
              .build();
        }
      }
    }
    return getUpdateReservationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UpdateReservationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UpdateReservationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UpdateReservationServiceStub>() {
        @java.lang.Override
        public UpdateReservationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UpdateReservationServiceStub(channel, callOptions);
        }
      };
    return UpdateReservationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UpdateReservationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UpdateReservationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UpdateReservationServiceBlockingStub>() {
        @java.lang.Override
        public UpdateReservationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UpdateReservationServiceBlockingStub(channel, callOptions);
        }
      };
    return UpdateReservationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UpdateReservationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UpdateReservationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UpdateReservationServiceFutureStub>() {
        @java.lang.Override
        public UpdateReservationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UpdateReservationServiceFutureStub(channel, callOptions);
        }
      };
    return UpdateReservationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void updateReservation(reservation.ReservationOuterClass.Reservation request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateReservationMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service UpdateReservationService.
   */
  public static abstract class UpdateReservationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return UpdateReservationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service UpdateReservationService.
   */
  public static final class UpdateReservationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<UpdateReservationServiceStub> {
    private UpdateReservationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UpdateReservationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UpdateReservationServiceStub(channel, callOptions);
    }

    /**
     */
    public void updateReservation(reservation.ReservationOuterClass.Reservation request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateReservationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service UpdateReservationService.
   */
  public static final class UpdateReservationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<UpdateReservationServiceBlockingStub> {
    private UpdateReservationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UpdateReservationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UpdateReservationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public reservation.ReservationOuterClass.Reservation updateReservation(reservation.ReservationOuterClass.Reservation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateReservationMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UpdateReservationService.
   */
  public static final class UpdateReservationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<UpdateReservationServiceFutureStub> {
    private UpdateReservationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UpdateReservationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UpdateReservationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.ReservationOuterClass.Reservation> updateReservation(
        reservation.ReservationOuterClass.Reservation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateReservationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_UPDATE_RESERVATION = 0;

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
        case METHODID_UPDATE_RESERVATION:
          serviceImpl.updateReservation((reservation.ReservationOuterClass.Reservation) request,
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
          getUpdateReservationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.ReservationOuterClass.Reservation,
              reservation.ReservationOuterClass.Reservation>(
                service, METHODID_UPDATE_RESERVATION)))
        .build();
  }

  private static abstract class UpdateReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UpdateReservationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return reservation.ReservationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UpdateReservationService");
    }
  }

  private static final class UpdateReservationServiceFileDescriptorSupplier
      extends UpdateReservationServiceBaseDescriptorSupplier {
    UpdateReservationServiceFileDescriptorSupplier() {}
  }

  private static final class UpdateReservationServiceMethodDescriptorSupplier
      extends UpdateReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    UpdateReservationServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (UpdateReservationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UpdateReservationServiceFileDescriptorSupplier())
              .addMethod(getUpdateReservationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
