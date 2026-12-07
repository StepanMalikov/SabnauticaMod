package dev.sabnauticamod.client;
import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.fauna.AquaticFaunaEntity;
import dev.sabnauticamod.fauna.FaunaSpecies;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import java.util.ArrayList;
import java.util.List;
/** Shape-family voxel rigs with animated fins, tails, tentacles, legs and body segments. */
public final class AquaticFaunaModel extends HierarchicalModel<AquaticFaunaEntity>{
    private final ModelPart root,body,head,tail,leftFin,rightFin,dorsal;private final List<ModelPart> limbs=new ArrayList<>(),segments=new ArrayList<>();private final FaunaSpecies species;
    public AquaticFaunaModel(ModelPart root,FaunaSpecies species){this.root=root;this.species=species;body=root.getChild("body");head=body.getChild("head");tail=body.getChild("tail");leftFin=body.getChild("left_fin");rightFin=body.getChild("right_fin");dorsal=body.getChild("dorsal");for(int i=0;i<8;i++)limbs.add(body.getChild("limb_"+i));for(int i=0;i<3;i++)segments.add(body.getChild("segment_"+i));}
    public static ModelLayerLocation layer(FaunaSpecies s){return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SubnauticaMod.MOD_ID,s.id()),"main");}
    public static LayerDefinition createBodyLayer(FaunaSpecies s){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();float w,h,l;
        switch(s.shape()){case FISH->{w=4;h=3;l=7;}case RAY->{w=8;h=2;l=7;}case SHARK->{w=6;h=4.5F;l=12;}case LEVIATHAN->{w=12;h=8;l=22;}case CRAWLER->{w=5;h=3.5F;l=6;}case JELLY->{w=8;h=3;l=8;}case SERPENT->{w=6;h=4.5F;l=12;}case SQUID->{w=8;h=6;l=9;}case FLOATING->{w=10;h=8;l=10;}case DRAGON->{w=14;h=10;l=24;}case EMPEROR->{w=13;h=9;l=20;}case LIZARD->{w=8;h=6;l=12;}case LARVA->{w=4;h=3;l=5;}case AMOEBOID->{w=7;h=6;l=7;}default->throw new IllegalStateException();}
        PartDefinition body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0,0).addBox(-w/2,-h/2,-l/2,w,h,l),PartPose.offset(0,16,0));
        float hw=w*0.82F,hh=Math.max(2,h*0.82F),hl=Math.max(2,l*0.34F);
        body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,24).addBox(-hw/2,-hh/2,-hl,hw,hh,hl),PartPose.offset(0,0,-l/2+1));
        PartDefinition tail=body.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(32,0).addBox(-Math.max(1,w*0.18F),-h*0.2F,0,Math.max(2,w*0.36F),Math.max(2,h*0.4F),Math.max(3,l*0.48F)),PartPose.offset(0,0,l/2-1));
        tail.addOrReplaceChild("tail_fin",CubeListBuilder.create().texOffs(42,24).addBox(-w*0.35F,-h*0.55F,Math.max(2,l*0.38F),w*0.7F,h*1.1F,1.5F),PartPose.ZERO);
        float fw=s.shape()==FaunaSpecies.Shape.RAY?w*0.95F:w*0.45F,fh=s.shape()==FaunaSpecies.Shape.RAY?1.2F:Math.max(1,h*0.24F),fl=s.shape()==FaunaSpecies.Shape.RAY?l*0.48F:Math.max(2,l*0.28F);
        body.addOrReplaceChild("left_fin",CubeListBuilder.create().texOffs(0,42).addBox(0,-fh/2,-fl/2,fw,fh,fl),PartPose.offset(w/2-0.5F,0,0));
        body.addOrReplaceChild("right_fin",CubeListBuilder.create().texOffs(0,42).mirror().addBox(-fw,-fh/2,-fl/2,fw,fh,fl).mirror(false),PartPose.offset(-w/2+0.5F,0,0));
        body.addOrReplaceChild("dorsal",CubeListBuilder.create().texOffs(24,42).addBox(-0.8F,-h*0.95F,-l*0.12F,1.6F,Math.max(1.5F,h*0.65F),Math.max(2,l*0.22F)),PartPose.ZERO);
        int n=switch(s.shape()){case CRAWLER,LIZARD,DRAGON,EMPEROR->4;case JELLY,FLOATING->6;case SQUID->8;default->0;};
        for(int i=0;i<8;i++){CubeListBuilder b=CubeListBuilder.create();if(i<n){if(s.shape()==FaunaSpecies.Shape.CRAWLER||s.shape()==FaunaSpecies.Shape.LIZARD||s.shape()==FaunaSpecies.Shape.DRAGON||s.shape()==FaunaSpecies.Shape.EMPEROR)b.texOffs(32,44).addBox(-0.65F,0,-0.65F,1.3F,Math.max(2,h*0.75F),1.3F);else b.texOffs(42,44).addBox(-0.65F,0,-0.65F,1.3F,Math.max(4,l*0.62F),1.3F);}float side=i%2==0?-1:1,row=i/2-1;body.addOrReplaceChild("limb_"+i,b,PartPose.offset(side*w*0.33F,h*0.15F,row*l*0.25F));}
        for(int i=0;i<3;i++){CubeListBuilder b=CubeListBuilder.create();if(s.shape()==FaunaSpecies.Shape.SERPENT||s.shape()==FaunaSpecies.Shape.LEVIATHAN||s.shape()==FaunaSpecies.Shape.DRAGON||s.shape()==FaunaSpecies.Shape.EMPEROR){float sw=w*(0.78F-i*0.13F),sh=h*(0.78F-i*0.13F);b.texOffs(24,52).addBox(-sw/2,-sh/2,0,sw,sh,Math.max(2,l*0.22F));}body.addOrReplaceChild("segment_"+i,b,PartPose.offset(0,0,l*0.18F+i*l*0.22F));}
        return LayerDefinition.create(mesh,64,64);
    }
    @Override public void setupAnim(AquaticFaunaEntity e,float limbSwing,float limbSwingAmount,float age,float yaw,float pitch){
        float speed=switch(species.shape()){case FISH,SHARK,RAY->0.23F;case SERPENT,SQUID->0.15F;case LEVIATHAN,DRAGON,EMPEROR->0.075F;default->0.12F;};
        float phase=age*speed,amp=species.aggressive()?0.42F:0.25F;body.y=16+Mth.sin(phase*0.7F)*0.35F;body.yRot=Mth.sin(phase)*amp*0.18F;head.xRot=Mth.sin(phase*0.5F)*0.05F;tail.yRot=Mth.sin(phase)*amp;tail.xRot=Mth.cos(phase*0.8F)*0.04F;leftFin.zRot=Mth.sin(phase*1.2F)*0.42F;rightFin.zRot=-leftFin.zRot;dorsal.zRot=Mth.sin(phase*0.5F)*0.035F;
        for(int i=0;i<limbs.size();i++){ModelPart p=limbs.get(i);p.xRot=Mth.sin(phase+i*0.7F)*(species.shape()==FaunaSpecies.Shape.SQUID?0.32F:0.18F);p.zRot=Mth.cos(phase+i*0.7F)*0.12F*(i%2==0?1:-1);}for(int i=0;i<segments.size();i++)segments.get(i).yRot=Mth.sin(phase-i*0.65F)*0.08F;
    }
    @Override public ModelPart root(){return root;}
}
