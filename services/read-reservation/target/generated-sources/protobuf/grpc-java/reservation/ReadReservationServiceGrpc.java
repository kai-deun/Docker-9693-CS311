package reservation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: reservation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ReadReservationServiceGrpc {

  private ReadReservationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "reservation.ReadReservationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<reservation.ReservationOuterClass.ReadReservationRequest,
      reservation.ReservationOuterClass.Reservation> getReadReservationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReadReservation",
      requestType = reservation.ReservationOuterClass.ReadReservationRequest.class,
      responseType = reservation.ReservationOuterClass.Reservation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.ReservationOuterClass.ReadReservationRequest,
      reservation.ReservationOuterClass.Reservation> getReadReservationMethod() {
    io.grpc.MethodDescriptor<reservation.ReservationOuterClass.ReadReservationRequest, reservation.ReservationOuterClass.Reservation> getReadReservationMethod;
    if ((getReadReservationMethod = ReadReservationServiceGrpc.getReadReservationMethod) == null) {
      synchronized (ReadReservationServiceGrpc.class) {
        if ((getReadReservationMethod = ReadReservationServiceGrpc.getReadReservationMethod) == null) {
          ReadReservationServiceGrpc.getReadReservationMethod = getReadReservationMethod =
              io.grpc.MethodDescriptor.<reservation.ReservationOuterClass.ReadReservationRequest, reservation.ReservationOuterClass.Reservation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReadReservation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.ReadReservationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.Reservation.getDefaultInstance()))
              .setSchemaDescriptor(new ReadReservationServiceMethodDescriptorSupplier("ReadReservation"))
              .build();
        }
      }
    }
    return getReadReservationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<reservation.ReservationOuterClass.ListReservationsRequest,
      reservation.ReservationOuterClass.ListReservationsResponse> getListReservationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListReservations",
      requestType = reservation.ReservationOuterClass.ListReservationsRequest.class,
      responseType = reservation.ReservationOuterClass.ListReservationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.ReservationOuterClass.ListReservationsRequest,
      reservation.ReservationOuterClass.ListReservationsResponse> getListReservationsMethod() {
    io.grpc.MethodDescriptor<reservation.ReservationOuterClass.ListReservationsRequest, reservation.ReservationOuterClass.ListReservationsResponse> getListReservationsMethod;
    if ((getListReservationsMethod = ReadReservationServiceGrpc.getListReservationsMethod) == null) {
      synchronized (ReadReservationServiceGrpc.class) {
        if ((getListReservationsMethod = ReadReservationServiceGrpc.getListReservationsMethod) == null) {
          ReadReservationServiceGrpc.getListReservationsMethod = getListReservationsMethod =
              io.grpc.MethodDescriptor.<reservation.ReservationOuterClass.ListReservationsRequest, reservation.ReservationOuterClass.ListReservationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListReservations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.ListReservationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.ListReservationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReadReservationServiceMethodDescriptorSupplier("ListReservations"))
              .build();
        }
      }
    }
    return getListReservationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<reservation.ReservationOuterClass.Reservation,
      reservation.ReservationOuterClass.Reservation> getSyncReservationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SyncReservation",
      requestType = reservation.ReservationOuterClass.Reservation.class,
      responseType = reservation.ReservationOuterClass.Reservation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.ReservationOuterClass.Reservation,
      reservation.ReservationOuterClass.Reservation> getSyncReservationMethod() {
    io.grpc.MethodDescriptor<reservation.ReservationOuterClass.Reservation, reservation.ReservationOuterClass.Reservation> getSyncReservationMethod;
    if ((getSyncReservationMethod = ReadReservationServiceGrpc.getSyncReservationMethod) == null) {
      synchronized (ReadReservationServiceGrpc.class) {
        if ((getSyncReservationMethod = ReadReservationServiceGrpc.getSyncReservationMethod) == null) {
          ReadReservationServiceGrpc.getSyncReservationMethod = getSyncReservationMethod =
              io.grpc.MethodDescriptor.<reservation.ReservationOuterClass.Reservation, reservation.ReservationOuterClass.Reservation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SyncReservation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.Reservation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.Reservation.getDefaultInstance()))
              .setSchemaDescriptor(new ReadReservationServiceMethodDescriptorSupplier("SyncReservation"))
              .build();
        }
      }
    }
    return getSyncReservationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<reservation.ReservationOuterClass.DeleteSyncRequest,
      reservation.ReservationOuterClass.DeleteSyncResponse> getDeleteSyncMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteSync",
      requestType = reservation.ReservationOuterClass.DeleteSyncRequest.class,
      responseType = reservation.ReservationOuterClass.DeleteSyncResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<reservation.ReservationOuterClass.DeleteSyncRequest,
      reservation.ReservationOuterClass.DeleteSyncResponse> getDeleteSyncMethod() {
    io.grpc.MethodDescriptor<reservation.ReservationOuterClass.DeleteSyncRequest, reservation.ReservationOuterClass.DeleteSyncResponse> getDeleteSyncMethod;
    if ((getDeleteSyncMethod = ReadReservationServiceGrpc.getDeleteSyncMethod) == null) {
      synchronized (ReadReservationServiceGrpc.class) {
        if ((getDeleteSyncMethod = ReadReservationServiceGrpc.getDeleteSyncMethod) == null) {
          ReadReservationServiceGrpc.getDeleteSyncMethod = getDeleteSyncMethod =
              io.grpc.MethodDescriptor.<reservation.ReservationOuterClass.DeleteSyncRequest, reservation.ReservationOuterClass.DeleteSyncResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteSync"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.DeleteSyncRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  reservation.ReservationOuterClass.DeleteSyncResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReadReservationServiceMethodDescriptorSupplier("DeleteSync"))
              .build();
        }
      }
    }
    return getDeleteSyncMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ReadReservationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReadReservationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReadReservationServiceStub>() {
        @java.lang.Override
        public ReadReservationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReadReservationServiceStub(channel, callOptions);
        }
      };
    return ReadReservationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ReadReservationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReadReservationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReadReservationServiceBlockingStub>() {
        @java.lang.Override
        public ReadReservationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReadReservationServiceBlockingStub(channel, callOptions);
        }
      };
    return ReadReservationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ReadReservationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReadReservationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReadReservationServiceFutureStub>() {
        @java.lang.Override
        public ReadReservationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReadReservationServiceFutureStub(channel, callOptions);
        }
      };
    return ReadReservationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void readReservation(reservation.ReservationOuterClass.ReadReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReadReservationMethod(), responseObserver);
    }

    /**
     */
    default void listReservations(reservation.ReservationOuterClass.ListReservationsRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.ListReservationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListReservationsMethod(), responseObserver);
    }

    /**
     */
    default void syncReservation(reservation.ReservationOuterClass.Reservation request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSyncReservationMethod(), responseObserver);
    }

    /**
     */
    default void deleteSync(reservation.ReservationOuterClass.DeleteSyncRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.DeleteSyncResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteSyncMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ReadReservationService.
   */
  public static abstract class ReadReservationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ReadReservationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ReadReservationService.
   */
  public static final class ReadReservationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ReadReservationServiceStub> {
    private ReadReservationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReadReservationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReadReservationServiceStub(channel, callOptions);
    }

    /**
     */
    public void readReservation(reservation.ReservationOuterClass.ReadReservationRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReadReservationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listReservations(reservation.ReservationOuterClass.ListReservationsRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.ListReservationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListReservationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void syncReservation(reservation.ReservationOuterClass.Reservation request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSyncReservationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteSync(reservation.ReservationOuterClass.DeleteSyncRequest request,
        io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.DeleteSyncResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteSyncMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ReadReservationService.
   */
  public static final class ReadReservationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ReadReservationServiceBlockingStub> {
    private ReadReservationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReadReservationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReadReservationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public reservation.ReservationOuterClass.Reservation readReservation(reservation.ReservationOuterClass.ReadReservationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReadReservationMethod(), getCallOptions(), request);
    }

    /**
     */
    public reservation.ReservationOuterClass.ListReservationsResponse listReservations(reservation.ReservationOuterClass.ListReservationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListReservationsMethod(), getCallOptions(), request);
    }

    /**
     */
    public reservation.ReservationOuterClass.Reservation syncReservation(reservation.ReservationOuterClass.Reservation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSyncReservationMethod(), getCallOptions(), request);
    }

    /**
     */
    public reservation.ReservationOuterClass.DeleteSyncResponse deleteSync(reservation.ReservationOuterClass.DeleteSyncRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteSyncMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReadReservationService.
   */
  public static final class ReadReservationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ReadReservationServiceFutureStub> {
    private ReadReservationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReadReservationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReadReservationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.ReservationOuterClass.Reservation> readReservation(
        reservation.ReservationOuterClass.ReadReservationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReadReservationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.ReservationOuterClass.ListReservationsResponse> listReservations(
        reservation.ReservationOuterClass.ListReservationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListReservationsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.ReservationOuterClass.Reservation> syncReservation(
        reservation.ReservationOuterClass.Reservation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSyncReservationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<reservation.ReservationOuterClass.DeleteSyncResponse> deleteSync(
        reservation.ReservationOuterClass.DeleteSyncRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteSyncMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_READ_RESERVATION = 0;
  private static final int METHODID_LIST_RESERVATIONS = 1;
  private static final int METHODID_SYNC_RESERVATION = 2;
  private static final int METHODID_DELETE_SYNC = 3;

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
        case METHODID_READ_RESERVATION:
          serviceImpl.readReservation((reservation.ReservationOuterClass.ReadReservationRequest) request,
              (io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation>) responseObserver);
          break;
        case METHODID_LIST_RESERVATIONS:
          serviceImpl.listReservations((reservation.ReservationOuterClass.ListReservationsRequest) request,
              (io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.ListReservationsResponse>) responseObserver);
          break;
        case METHODID_SYNC_RESERVATION:
          serviceImpl.syncReservation((reservation.ReservationOuterClass.Reservation) request,
              (io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.Reservation>) responseObserver);
          break;
        case METHODID_DELETE_SYNC:
          serviceImpl.deleteSync((reservation.ReservationOuterClass.DeleteSyncRequest) request,
              (io.grpc.stub.StreamObserver<reservation.ReservationOuterClass.DeleteSyncResponse>) responseObserver);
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
          getReadReservationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.ReservationOuterClass.ReadReservationRequest,
              reservation.ReservationOuterClass.Reservation>(
                service, METHODID_READ_RESERVATION)))
        .addMethod(
          getListReservationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.ReservationOuterClass.ListReservationsRequest,
              reservation.ReservationOuterClass.ListReservationsResponse>(
                service, METHODID_LIST_RESERVATIONS)))
        .addMethod(
          getSyncReservationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.ReservationOuterClass.Reservation,
              reservation.ReservationOuterClass.Reservation>(
                service, METHODID_SYNC_RESERVATION)))
        .addMethod(
          getDeleteSyncMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              reservation.ReservationOuterClass.DeleteSyncRequest,
              reservation.ReservationOuterClass.DeleteSyncResponse>(
                service, METHODID_DELETE_SYNC)))
        .build();
  }

  private static abstract class ReadReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ReadReservationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return reservation.ReservationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ReadReservationService");
    }
  }

  private static final class ReadReservationServiceFileDescriptorSupplier
      extends ReadReservationServiceBaseDescriptorSupplier {
    ReadReservationServiceFileDescriptorSupplier() {}
  }

  private static final class ReadReservationServiceMethodDescriptorSupplier
      extends ReadReservationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ReadReservationServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ReadReservationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ReadReservationServiceFileDescriptorSupplier())
              .addMethod(getReadReservationMethod())
              .addMethod(getListReservationsMethod())
              .addMethod(getSyncReservationMethod())
              .addMethod(getDeleteSyncMethod())
              .build();
        }
      }
    }
    return result;
  }
}
